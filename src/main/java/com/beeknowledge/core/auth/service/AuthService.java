package com.beeknowledge.core.auth.service;

import com.beeknowledge.exception.BadRequestException;
import com.beeknowledge.exception.UnauthorizedException;
import com.beeknowledge.model.dto.request.auth.LoginRequest;
import com.beeknowledge.model.dto.request.auth.SignUpRequest;
import com.beeknowledge.model.dto.response.auth.AuthResponse;
import com.beeknowledge.entity.User;
import com.beeknowledge.model.enums.Role;
import com.beeknowledge.repository.UserRepository;
import com.beeknowledge.core.auth.security.JwtTokenProvider;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.benmanes.caffeine.cache.Cache;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Value;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

import com.beeknowledge.entity.Session;
import com.beeknowledge.repository.SessionRepository;
import com.beeknowledge.util.RequestUtils;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    // --- Dependencies Cũ ---
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuthenticationManager authenticationManager;
    private final SessionRepository sessionRepository;

    // --- Dependencies Mới cho OTP (Dùng Caffeine) ---
    private final Cache<String, String> otpCache;
    private final Cache<String, String> registrationDataCache;
    private final JavaMailSender mailSender;
    private final ObjectMapper objectMapper;

    // --- Hằng số cho OTP ---
    private static final long OTP_EXPIRATION_MINUTES = 5;
    private static final String OTP_KEY_PREFIX = "otp:register:";
    private static final String DATA_KEY_PREFIX = "data:register:";
    private static final String RESET_KEY_PREFIX = "otp:reset:";

    /**
     * BƯỚC 1: Bắt đầu đăng ký (Gửi OTP, lưu tạm bằng Caffeine)
     */
    @Transactional(propagation = Propagation.NEVER) // Không cần transaction CSDL ở bước này
    public String initiateRegistration(SignUpRequest request) {
        log.info("Bắt đầu đăng ký cho email: {}", request.getEmail());
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email đã tồn tại");
        }
        if (userRepository.existsByMssv(request.getStudentId())) {
            throw new BadRequestException("Mã sinh viên đã tồn tại");
        }

        // 1. Tạo OTP
        String otp = generateOtp(6);

        // 2. Gửi Email
        try {
            sendOtpEmail(request.getEmail(), request.getFullName(), otp);
            log.info("Đã gửi OTP đến: {}", request.getEmail());
        } catch (Exception e) {
            log.error("Lỗi khi gửi email OTP đến {}: {}", request.getEmail(), e.getMessage());
            throw new RuntimeException("Không thể gửi email xác thực. Vui lòng thử lại.", e);
        }

        // 3. Lưu OTP và Data vào Cache (Thay thế Redis)
        try {
            String otpKey = OTP_KEY_PREFIX + request.getEmail();
            String dataKey = DATA_KEY_PREFIX + request.getEmail();
            String requestJson = objectMapper.writeValueAsString(request);

            otpCache.put(otpKey, otp);
            registrationDataCache.put(dataKey, requestJson);

            log.info("Đã lưu OTP và dữ liệu đăng ký tạm thời vào Cache cho: {}", request.getEmail());

        } catch (JsonProcessingException e) {
            log.error("Lỗi khi serialize SignUpRequest: {}", e.getMessage());
            throw new RuntimeException("Lỗi hệ thống, không thể xử lý đăng ký.", e);
        }

        return "Đã gửi OTP đến email: " + request.getEmail() + ". Vui lòng kiểm tra hộp thư của bạn.";
    }

    /**
     * BƯỚC 2: Hoàn tất đăng ký (Xác thực OTP, tạo User)
     */
    @Transactional // Cần transaction CSDL ở bước này
    public AuthResponse completeRegistration(String email, String otp, HttpServletRequest httpRequest) {

        log.info("Bắt đầu xác thực OTP cho email: {}", email);

        // 1. Lấy OTP từ Cache
        String otpKey = OTP_KEY_PREFIX + email;
        String storedOtp = otpCache.getIfPresent(otpKey); // Lấy nếu tồn tại

        // 2. Xác thực OTP
        if (storedOtp == null) {
            log.warn("Xác thực thất bại: OTP đã hết hạn hoặc không tồn tại cho {}", email);
            throw new BadRequestException("OTP đã hết hạn hoặc không tồn tại.");
        }
        if (!storedOtp.equals(otp)) {
            log.warn("Xác thực thất bại: Mã OTP không chính xác cho {}", email);
            throw new BadRequestException("Mã OTP không chính xác.");
        }

        log.info("Xác thực OTP thành công cho: {}", email);

        // 3. Lấy data đăng ký từ Cache
        String dataKey = DATA_KEY_PREFIX + email;
        String requestJson = registrationDataCache.getIfPresent(dataKey);

        if (requestJson == null) {
            log.warn("Xác thực thất bại: Phiên đăng ký đã hết hạn cho {}", email);
            throw new BadRequestException("Phiên đăng ký đã hết hạn. Vui lòng thử lại.");
        }

        SignUpRequest request;
        try {
            request = objectMapper.readValue(requestJson, SignUpRequest.class);
        } catch (JsonProcessingException e) {
            log.error("Lỗi nghiêm trọng: Không thể parse JSON data từ cache cho {}", email, e);
            throw new RuntimeException("Lỗi dữ liệu phiên đăng ký. Vui lòng thử lại.", e);
        }

        // 4. Tạo User
        User savedUser = createUserTransaction(request);
        handlePostSignup(savedUser); // Logic sau khi đăng ký (nếu có)

        // 5. Tạo Token & Session
        String accessToken = jwtTokenProvider.generateAccessToken(savedUser.getId());
        String refreshToken = jwtTokenProvider.generateRefreshToken(savedUser.getId());
        String refreshTokenHash = hashToken(refreshToken);
        createSession(savedUser, refreshTokenHash, httpRequest);

        // 6. Xóa key khỏi Cache
        otpCache.invalidate(otpKey);
        registrationDataCache.invalidate(dataKey);
        log.info("Đã hoàn tất đăng ký và xóa cache cho: {}", email);

        // 7. Trả về kết quả
        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .userId(savedUser.getId())
                .email(savedUser.getEmail())
                .fullName(savedUser.getFullName())
                .role(savedUser.getRole().name())
                .profileCompleted(false) // User mới, profile chưa hoàn tất
                .build();
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public User createUserTransaction(SignUpRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email đã tồn tại");
        }
        if (userRepository.existsByMssv(request.getStudentId())) {
            throw new BadRequestException("Mã sinh viên đã tồn tại");
        }

        User user = User.builder()
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullName())
                .mssv(request.getStudentId())
                .role(Role.USER)
                .totalPoints(0)
                .isBanned(false)
                .profileCompletedAt(null)
                .emailVerifiedAt(LocalDateTime.now())
                .build();

        return userRepository.saveAndFlush(user);
    }
    private void handlePostSignup(User user) {
        log.info("Đã chạy handlePostSignup cho user: {}", user.getId());
    }
    @Transactional
    public AuthResponse login(LoginRequest request, HttpServletRequest httpRequest) {
        String input = request.getEmailOrStudentId().trim();
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(input, request.getPassword())
            );
        } catch (Exception e) {
            throw new UnauthorizedException("Email/MSSV hoặc mật khẩu không hợp lệ");
        }

        User user = findUserByEmailOrMssv(input);
        userRepository.updateLastLogin(user.getId(), LocalDateTime.now());

        String accessToken = jwtTokenProvider.generateAccessToken(user.getId());
        String refreshToken = jwtTokenProvider.generateRefreshToken(user.getId());
        String refreshTokenHash = hashToken(refreshToken);

        createSession(user, refreshTokenHash, httpRequest);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .userId(user.getId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .role(user.getRole().name())
                .profileCompleted(user.isProfileCompleted())
                .build();
    }

    private User findUserByEmailOrMssv(String input) {
        if (input.contains("@")) {
            return userRepository.findByEmail(input)
                    .orElseThrow(() -> new UnauthorizedException("Không tìm thấy email"));
        } else {
            return userRepository.findByMssv(input)
                    .orElseThrow(() -> new UnauthorizedException("Mật khẩu sai hoặc tài khoản không tồn tại"));
        }
    }

    @Transactional
    public AuthResponse refreshToken(String refreshToken) {
        if (!jwtTokenProvider.validateToken(refreshToken)) {
            throw new UnauthorizedException("Refresh token không hợp lệ hoặc đã hết hạn");
        }

        UUID userId = UUID.fromString(jwtTokenProvider.getUserIdFromToken(refreshToken));
        String refreshTokenHash = hashToken(refreshToken);

        Session session = sessionRepository.findByUserIdAndRefreshTokenHash(userId, refreshTokenHash)
                .orElseThrow(() -> new UnauthorizedException("Không tìm thấy session hợp lệ"));

        if (session.isRevoked() || session.isExpired()) {
            throw new UnauthorizedException(session.isRevoked() ? "Phiên đăng nhập đã bị thu hồi" : "Phiên đăng nhập đã hết hạn");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UnauthorizedException("Không tìm thấy người dùng"));
        if (user.getIsBanned()) {
            throw new UnauthorizedException("Tài khoản của bạn đã bị khóa");
        }

        session.updateLastActive();
        sessionRepository.save(session);

        String newAccessToken = jwtTokenProvider.generateAccessToken(userId);

        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(refreshToken)
                .userId(user.getId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .role(user.getRole().name())
                .profileCompleted(user.isProfileCompleted())
                .build();
    }

    /**
     * Đăng xuất: thu hồi refresh token tương ứng
     */
    @Transactional
    public void logout(String refreshToken) {
        if (!jwtTokenProvider.validateToken(refreshToken)) return;

        UUID userId = UUID.fromString(jwtTokenProvider.getUserIdFromToken(refreshToken));
        String refreshTokenHash = hashToken(refreshToken);

        sessionRepository.findByUserIdAndRefreshTokenHash(userId, refreshTokenHash)
                .ifPresent(session -> {
                    session.revoke();
                    sessionRepository.save(session);
                });
    }

    /**
     * Tạo session mới khi đăng nhập hoặc đăng ký
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    protected void createSession(User user, String refreshTokenHash, HttpServletRequest httpRequest) {
        String ipAddress = RequestUtils.getClientIp(httpRequest);
        String userAgent = RequestUtils.getUserAgent(httpRequest);

        Session session = Session.builder()
                .user(user)
                .refreshTokenHash(refreshTokenHash)
                .revoked(false)
                .ipAddress(ipAddress)
                .userAgent(userAgent)
                .expiresAt(LocalDateTime.now().plusDays(7))
                .lastActiveAt(LocalDateTime.now())
                .build();

        sessionRepository.save(session);
    }

    /**
     * Hash token bằng SHA-256 để lưu an toàn trong DB
     */
    private String hashToken(String token) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(token.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Lỗi khi hash token", e);
        }
    }

    /**
     * Helper: Tạo mã OTP ngẫu nhiên
     */
    private String generateOtp(int length) {
        Random random = new Random();
        StringBuilder otp = new StringBuilder();
        for (int i = 0; i < length; i++) {
            otp.append(random.nextInt(10));
        }
        return otp.toString();
    }
    public void sendOtpEmail(String toEmail, String fullName, String otp) {
        String appName = "BeeKnowledge";
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(toEmail);
            helper.setSubject("[" + appName + "] Mã xác thực đăng ký của bạn");
            String htmlContent = buildOtpEmailHtml(appName, fullName, otp);
            helper.setText(htmlContent, true);

            // Đính kèm logo
            // CHÚ Ý: Đảm bảo file "logo.png" tồn tại trong "resources/img/"
            ClassPathResource logo = new ClassPathResource("img/sign-military-rank-yellow-crest-logo.jpg");
            helper.addInline("logoImage", logo);

            // ĐÍNH KÈM BANNER (THÊM MỚI)
            // CHÚ Ý: Đảm bảo file "banner.png" tồn tại trong "resources/img/"
            ClassPathResource banner = new ClassPathResource("img/Screenshot 2025-10-24 103926.png");
            helper.addInline("bannerImage", banner);

            mailSender.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
            throw new RuntimeException("Không thể gửi email OTP", e);
        }
    }
    @Value("${app.base-url}")
    private String appBaseUrl;
    private String buildOtpEmailHtml(String appName, String fullName, String otp) {
        String formattedOtp = formatOtpWithColors(otp);

        // !!! QUAN TRỌNG: Thay URL này bằng link public đến file ảnh nền tổ ong của bạn
        String hostedBgUrl = "https://img.freepik.com/premium-photo/hexagonal-abstract-metal-background-with-light_956414-757.jpg";

        return String.format(
                // CẬP NHẬT: Dùng <table> 100% làm nền
                "<table width='100%%' height='100%%' cellpadding='0' cellspacing='0' border='0' " +
                        "       style='font-family: Arial, sans-serif; line-height: 1.6; margin: 0; padding: 20px 0; background-color: #FFFBEF; background-image: url(\"%s\"); background-repeat: repeat;' " +
                        "       background='%s'>" + // Thuộc tính HTML 'background' cho Outlook/client cũ
                        "  <tr>" +
                        "    <td align='center' valign='top'>" +
                        // Bảng nội dung chính (card trắng)
                        "      <table width='600' cellpadding='0' cellspacing='0' border='0' style='border: 1px solid #ddd; border-radius: 16px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); overflow: hidden; background-color: #ffffff; margin: 20px 0;'>" +
                        "          " +
                        // 1. Hàng Logo
                        "          <tr>" +
                        "            <td align='center' style='padding: 30px; background-color: #ffffff;'>" +
                        "              <img src='cid:logoImage' alt='%s Logo' style='width: 120px; height: auto;' />" +
                        "            </td>" +
                        "          </tr>" +
                        "          " +
                        // 2. Hàng Banner
                        "          <tr>" +
                        "            <td align='center' style='padding: 0 30px 30px 30px;'>" +
                        "              <img src='cid:bannerImage' alt='%s Banner' style='width: 100%%; height: auto; border-radius: 8px;' />" +
                        "            </td>" +
                        "          </tr>" +
                        "          " +
                        // 3. Hàng Nội dung chính
                        "          <tr>" +
                        "            <td align='center' style='padding: 40px 30px; background-color: #ffffff;'>" +
                        "              <h2 style='color: #333; margin-top: 0;'>Chào %s,</h2>" +
                        "              <p style='color: #555; font-size: 16px;'>" +
                        "                Cảm ơn bạn đã đăng ký tài khoản tại <strong>%s</strong>." +
                        "              </p>" +
                        "              <p style='color: #555; font-size: 16px;'>Mã OTP của bạn là:</p>" +
                        "              " +
                        // 4. Hàng OTP
                        "              <div style='margin: 30px 0;'>" +
                        "                %s" + // Nội dung OTP từ formatOtpWithColors
                        "              </div>" +
                        "              <p style='color: #777; font-size: 14px;'>" +
                        "                Mã này sẽ hết hạn sau <strong>%d phút</strong>." +
                        "              </p>" +
                        "            </td>" +
                        "          </tr>" +
                        "          " +
                        // 5. Hàng Footer
                        "          <tr>" +
                        "            <td align='center' style='padding: 20px 30px; background-color: #f4f4f4; color: #aaa; font-size: 12px;'>" +
                        "              <p>Trân trọng,<br>Đội ngũ %s</p>" +
                        "              <p>&copy; 2025 %s. All rights reserved.</p>" +
                        "            </td>" +
                        "          </tr>" +
                        "        </table>" + // Hết bảng card trắng
                        "      </td>" +
                        "    </tr>" +
                        "</table>", // Hết bảng nền 100%

                hostedBgUrl, // 1. Cho CSS background-image
                hostedBgUrl, // 2. Cho HTML background attribute
                appName,     // 3. alt logo
                appName,     // 4. alt banner
                fullName,    // 5. Chào %s,
                appName,     // 6. tại <strong>%s</strong>
                formattedOtp, // 7. OTP
                OTP_EXPIRATION_MINUTES, // 8. phút
                appName,     // 9. Đội ngũ %s
                appName      // 10. &copy; 2025 %s
        );
    }
    private String formatOtpWithColors(String otp) {
        // Mảng màu sắc cho chữ
        String[] colors = {
                "#F4A261", // Cam
                "#2A9D8F", // Xanh ngọc
                "#264653", // Xanh đậm
                "#E63946", // Đỏ
                "#F15BB5", // Hồng
                "#E9C46A"  // Vàng
        };

        StringBuilder styledOtp = new StringBuilder();
        for (int i = 0; i < otp.length(); i++) {
            char digit = otp.charAt(i);
            String color = colors[i % colors.length]; // Lấy màu xoay vòng

            // Style này tạo ra các ô vuông giống mẫu
            styledOtp.append(String.format(
                    "<span style='display: inline-block; " +
                            "width: 50px; " +       // Chiều rộng ô
                            "height: 70px; " +      // Chiều cao ô
                            "line-height: 70px; " +  // Căn giữa theo chiều dọc
                            "text-align: center; " +
                            "background-color: #f5f5f5; " + // Màu nền xám nhạt của ô
                            "border: 1px solid #eee; " +

                    "border-radius: 8px; " +  // Bo góc
                            "margin: 0 5px; " +       // Khoảng cách giữa các ô
                            "color: %s; " +           // Màu của số
                            "font-size: 42px; " +     // Cỡ chữ của số
                            "font-weight: bold;'>" +
                            "%c" +
                            "</span>",
                    color, digit
            ));
        }
        return styledOtp.toString();
    }
    @Transactional(propagation = Propagation.NEVER)
    public String initiatePasswordReset(String email) {
        log.info("Bắt đầu yêu cầu reset mật khẩu cho: {}", email);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BadRequestException("Email không tồn tại trong hệ thống."));
        String otp = generateOtp(6);
        try {
            sendPasswordResetEmail(user.getEmail(), user.getFullName(), otp);
            log.info("Đã gửi OTP reset mật khẩu đến: {}", email);
        } catch (Exception e) {
            log.error("Lỗi khi gửi email OTP reset đến {}: {}", email, e.getMessage());
            throw new RuntimeException("Không thể gửi email xác thực. Vui lòng thử lại.", e);
        }
        String resetKey = RESET_KEY_PREFIX + email;
        otpCache.put(resetKey, otp);
        log.info("Đã lưu OTP reset tạm thời vào Cache cho: {}", email);

        return "Đã gửi OTP reset mật khẩu đến email: " + email + ". Vui lòng kiểm tra hộp thư.";
    }
    @Transactional
    public String completePasswordReset(String email, String otp, String newPassword) {
        log.info("Bắt đầu hoàn tất reset mật khẩu cho: {}", email);
        String resetKey = RESET_KEY_PREFIX + email;
        String storedOtp = otpCache.getIfPresent(resetKey);
        if (storedOtp == null) {
            log.warn("Reset mật khẩu thất bại: OTP đã hết hạn hoặc không tồn tại cho {}", email);
            throw new BadRequestException("OTP đã hết hạn hoặc không tồn tại.");
        }
        if (!storedOtp.equals(otp)) {
            log.warn("Reset mật khẩu thất bại: Mã OTP không chính xác cho {}", email);
            throw new BadRequestException("Mã OTP không chính xác.");
        }
        log.info("Xác thực OTP reset thành công cho: {}", email);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BadRequestException("Email không tồn tại."));
        user.setPasswordHash(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        log.info("Đã thu hồi tất cả các phiên đăng nhập cũ của user: {}", user.getId());
        otpCache.invalidate(resetKey);
        log.info("Đã hoàn tất reset mật khẩu và xóa cache cho: {}", email);

        return "Cập nhật mật khẩu thành công. Bạn có thể đăng nhập bằng mật khẩu mới.";
    }
    private void sendPasswordResetEmail(String toEmail, String fullName, String otp) {
        String appName = "BeeKnowledge";

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(toEmail);
        msg.setSubject("[" + appName + "] Mã khôi phục mật khẩu của bạn");

        String text = String.format(
                "Chào %s,\n\n" +
                        "Chúng tôi nhận được yêu cầu khôi phục mật khẩu cho tài khoản của bạn tại %s.\n\n" +
                        "Mã OTP của bạn là: %s\n\n" +
                        "Nếu bạn không yêu cầu việc này, vui lòng bỏ qua email này.\n" +
                        "Mã này sẽ hết hạn sau %d phút.\n\n" +
                        "Trân trọng,\n" +
                        "Đội ngũ %s",
                fullName, appName, otp, OTP_EXPIRATION_MINUTES, appName
        );
        msg.setText(text);
        mailSender.send(msg);
    }

}

