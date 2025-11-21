 -- ============================================
-- BKLDB - Sample Data Generation
-- 10 records per table (21 tables)
-- ============================================

SET
FOREIGN_KEY_CHECKS = 0;

-- ============================================
-- 1. CAMPUSES (10 records)
-- ============================================
INSERT INTO campuses (id, name, address, created_at, updated_at)
VALUES (1, 'Cơ sở Lý Thường Kiệt', '268 Lý Thường Kiệt, P.14, Q.10, TP.HCM', NOW(), NOW()),
       (2, 'Cơ sở Dĩ An', 'P. Đông Hòa, TP. Dĩ An, Bình Dương', NOW(), NOW()),
       (3, 'Cơ sở Quận 1', '126 Nguyễn Thiện Thành, P.5, Q.3, TP.HCM', NOW(), NOW()),
       (4, 'Cơ sở Ninh Kiều', 'Khu 2, P. Xuân Khánh, Q. Ninh Kiều, TP. Cần Thơ', NOW(), NOW()),
       (5, 'Cơ sở Vĩnh Long', 'Phường 9, TP. Vĩnh Long, Vĩnh Long', NOW(), NOW()),
       (6, 'Cơ sở Phú Nhuận', '475A Điện Biên Phủ, P.25, Q. Bình Thạnh, TP.HCM', NOW(), NOW()),
       (7, 'Cơ sở Sóc Trăng', 'P.2, TP. Sóc Trăng, Sóc Trăng', NOW(), NOW()),
       (8, 'Cơ sở Bạc Liêu', 'P.3, TP. Bạc Liêu, Bạc Liêu', NOW(), NOW()),
       (9, 'Cơ sở Hậu Giang', 'Phường 6, TP. Vị Thanh, Hậu Giang', NOW(), NOW()),
       (10, 'Cơ sở Kiên Giang', 'Phường Vĩnh Thanh, TP. Rạch Giá, Kiên Giang', NOW(), NOW());

-- ============================================
-- 2. COURSES (10 records)
-- ============================================
INSERT INTO courses (id, name, start_year, created_at, updated_at)
VALUES (1, 'Khóa 2020', 2020, NOW(), NOW()),
       (2, 'Khóa 2021', 2021, NOW(), NOW()),
       (3, 'Khóa 2022', 2022, NOW(), NOW()),
       (4, 'Khóa 2023', 2023, NOW(), NOW()),
       (5, 'Khóa 2024', 2024, NOW(), NOW()),
       (6, 'Khóa 2019', 2019, NOW(), NOW()),
       (7, 'Khóa 2018', 2018, NOW(), NOW()),
       (8, 'Khóa 2017', 2017, NOW(), NOW()),
       (9, 'Khóa 2025', 2025, NOW(), NOW()),
       (10, 'Khóa 2016', 2016, NOW(), NOW());

-- ============================================
-- 3. MAJORS (10 records)
-- ============================================
INSERT INTO majors (id, name, slug, created_at, updated_at)
VALUES (1, 'Công nghệ thông tin', 'cong-nghe-thong-tin', NOW(), NOW()),
       (2, 'Khoa học máy tính', 'khoa-hoc-may-tinh', NOW(), NOW()),
       (3, 'Kỹ thuật phần mềm', 'ky-thuat-phan-mem', NOW(), NOW()),
       (4, 'Hệ thống thông tin', 'he-thong-thong-tin', NOW(), NOW()),
       (5, 'An toàn thông tin', 'an-toan-thong-tin', NOW(), NOW()),
       (6, 'Kỹ thuật điện tử', 'ky-thuat-dien-tu', NOW(), NOW()),
       (7, 'Kỹ thuật cơ khí', 'ky-thuat-co-khi', NOW(), NOW()),
       (8, 'Quản trị kinh doanh', 'quan-tri-kinh-doanh', NOW(), NOW()),
       (9, 'Kế toán', 'ke-toan', NOW(), NOW()),
       (10, 'Marketing', 'marketing', NOW(), NOW());

-- ============================================
-- 4. SPECIALIZATIONS (10 records)
-- ============================================
INSERT INTO specializations (id, major_id, name, slug, created_at, updated_at)
VALUES (1, 1, 'Phát triển phần mềm', 'phat-trien-phan-mem', NOW(), NOW()),
       (2, 1, 'Trí tuệ nhân tạo', 'tri-tue-nhan-tao', NOW(), NOW()),
       (3, 2, 'Khoa học dữ liệu', 'khoa-hoc-du-lieu', NOW(), NOW()),
       (4, 3, 'Phát triển Web', 'phat-trien-web', NOW(), NOW()),
       (5, 3, 'Phát triển Mobile', 'phat-trien-mobile', NOW(), NOW()),
       (6, 4, 'Quản trị hệ thống', 'quan-tri-he-thong', NOW(), NOW()),
       (7, 5, 'Mật mã học', 'mat-ma-hoc', NOW(), NOW()),
       (8, 8, 'Quản trị nhân sự', 'quan-tri-nhan-su', NOW(), NOW()),
       (9, 9, 'Kế toán quản trị', 'ke-toan-quan-tri', NOW(), NOW()),
       (10, 10, 'Marketing số', 'marketing-so', NOW(), NOW());

-- ============================================
-- 5. USERS (10 records)
-- ============================================
INSERT INTO users (id, email, password_hash, full_name, phone_number, mssv, bio, profile_image_url, role, campus_id,
                   course_id, specialization_id, total_points, is_banned, email_verified_at, profile_completed_at,
                   last_login_at, created_at, updated_at)
VALUES ('550e8400-e29b-41d4-a716-446655440001', 'admin@bkl.edu.vn',
        '$2y$12$hec2pwGG5Y6XT72HUpMFaOh6UvsJE3tS9CYSFn4vWNXQLvdqqgQti', 'Nguyễn Văn Admin', '0901234567', 'ADMIN001',
        'Quản trị viên hệ thống', 'https://i.pravatar.cc/300?img=1', 'ADMIN', 1, 6, 1, 5000, 0, NOW(), NOW(), NOW(),
        NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440002', 'nguyen.van.a@student.bkl.edu.vn',
        '$2y$12$hec2pwGG5Y6XT72HUpMFaOh6UvsJE3tS9CYSFn4vWNXQLvdqqgQti', 'Nguyễn Văn A', '0902345678', '2021600001',
        'Sinh viên năm 3 chuyên ngành CNTT', 'https://i.pravatar.cc/300?img=11', 'USER', 1, 2, 1, 1250, 0, NOW(), NOW(),
        NOW(), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440003', 'tran.thi.b@student.bkl.edu.vn',
        '$2y$12$hec2pwGG5Y6XT72HUpMFaOh6UvsJE3tS9CYSFn4vWNXQLvdqqgQti', 'Trần Thị B', '0903456789', '2022600002',
        'Đam mê lập trình và AI', 'https://i.pravatar.cc/300?img=23', 'USER', 2, 3, 2, 890, 0, NOW(), NOW(), NOW(),
        NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440004', 'le.van.c@student.bkl.edu.vn',
        '$2y$12$hec2pwGG5Y6XT72HUpMFaOh6UvsJE3tS9CYSFn4vWNXQLvdqqgQti', 'Lê Văn C', '0904567890', '2023600003',
        'Yêu thích Data Science', 'https://i.pravatar.cc/300?img=33', 'USER', 1, 4, 3, 670, 0, NOW(), NOW(), NOW(),
        NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440005', 'pham.thi.d@student.bkl.edu.vn',
        '$2y$12$hec2pwGG5Y6XT72HUpMFaOh6UvsJE3tS9CYSFn4vWNXQLvdqqgQti', 'Phạm Thị D', '0905678901', '2024600004',
        'Web Developer tương lai', 'https://i.pravatar.cc/300?img=45', 'USER', 3, 5, 4, 450, 0, NOW(), NOW(), NOW(),
        NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440006', 'hoang.van.e@student.bkl.edu.vn',
        '$2y$12$hec2pwGG5Y6XT72HUpMFaOh6UvsJE3tS9CYSFn4vWNXQLvdqqgQti', 'Hoàng Văn E', '0906789012', '2020600005',
        'Mobile App Developer', 'https://i.pravatar.cc/300?img=56', 'USER', 2, 1, 5, 1120, 0, NOW(), NOW(), NOW(),
        NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440007', 'vo.thi.f@student.bkl.edu.vn',
        '$2y$12$hec2pwGG5Y6XT72HUpMFaOh6UvsJE3tS9CYSFn4vWNXQLvdqqgQti', 'Võ Thị F', '0907890123', '2021600006',
        'Chuyên gia bảo mật tương lai', 'https://i.pravatar.cc/300?img=67', 'USER', 4, 2, 7, 980, 0, NOW(), NOW(),
        NOW(), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440008', 'dang.van.g@student.bkl.edu.vn',
        '$2y$12$hec2pwGG5Y6XT72HUpMFaOh6UvsJE3tS9CYSFn4vWNXQLvdqqgQti', 'Đặng Văn G', '0908901234', '2022600007',
        'Đam mê kinh doanh và công nghệ', 'https://i.pravatar.cc/300?img=78', 'USER', 5, 3, 8, 560, 0, NOW(), NOW(),
        NOW(), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440009', 'bui.thi.h@student.bkl.edu.vn',
        '$2y$12$hec2pwGG5Y6XT72HUpMFaOh6UvsJE3tS9CYSFn4vWNXQLvdqqgQti', 'Bùi Thị H', '0909012345', '2023600008',
        'Kế toán và phân tích dữ liệu', 'https://i.pravatar.cc/300?img=89', 'USER', 6, 4, 9, 340, 0, NOW(), NOW(),
        NOW(), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440010', 'do.van.i@student.bkl.edu.vn',
        '$2y$12$hec2pwGG5Y6XT72HUpMFaOh6UvsJE3tS9CYSFn4vWNXQLvdqqgQti', 'Đỗ Văn I', '0900123456', '2024600009',
        'Digital Marketing Enthusiast', 'https://i.pravatar.cc/300?img=90', 'USER', 7, 5, 10, 720, 0, NOW(), NOW(),
        NOW(), NOW(), NOW());

-- ============================================
-- 6. SESSIONS (10 records)
-- ============================================
INSERT INTO sessions (id, user_id, refresh_token_hash, ip_address, user_agent, expires_at, last_active_at, revoked,
                      created_at, updated_at)
VALUES ('650e8400-e29b-41d4-a716-446655440001', '550e8400-e29b-41d4-a716-446655440001',
        'a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6q7r8s9t0u1v2w3x4y5z6a7b8', '192.168.1.100',
        'Mozilla/5.0 (Windows NT 10.0; Win64; x64) Chrome/120.0.0.0', DATE_ADD(NOW(), INTERVAL 30 DAY), NOW(), 0, NOW(),
        NOW()),
       ('650e8400-e29b-41d4-a716-446655440002', '550e8400-e29b-41d4-a716-446655440002',
        'b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6q7r8s9t0u1v2w3x4y5z6a7b8c9', '192.168.1.101',
        'Mozilla/5.0 (iPhone; CPU iPhone OS 17_0 like Mac OS X) Safari/604.1', DATE_ADD(NOW(), INTERVAL 30 DAY), NOW(),
        0, NOW(), NOW()),
       ('650e8400-e29b-41d4-a716-446655440003', '550e8400-e29b-41d4-a716-446655440003',
        'c3d4e5f6g7h8i9j0k1l2m3n4o5p6q7r8s9t0u1v2w3x4y5z6a7b8c9d0', '192.168.1.102',
        'Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) Safari/605.1.15', DATE_ADD(NOW(), INTERVAL 30 DAY), NOW(), 0,
        NOW(), NOW()),
       ('650e8400-e29b-41d4-a716-446655440004', '550e8400-e29b-41d4-a716-446655440004',
        'd4e5f6g7h8i9j0k1l2m3n4o5p6q7r8s9t0u1v2w3x4y5z6a7b8c9d0e1', '192.168.1.103',
        'Mozilla/5.0 (Linux; Android 13) Chrome/120.0.0.0 Mobile', DATE_ADD(NOW(), INTERVAL 30 DAY), NOW(), 0, NOW(),
        NOW()),
       ('650e8400-e29b-41d4-a716-446655440005', '550e8400-e29b-41d4-a716-446655440005',
        'e5f6g7h8i9j0k1l2m3n4o5p6q7r8s9t0u1v2w3x4y5z6a7b8c9d0e1f2', '192.168.1.104',
        'Mozilla/5.0 (Windows NT 10.0; Win64; x64) Firefox/121.0', DATE_ADD(NOW(), INTERVAL 30 DAY), NOW(), 0, NOW(),
        NOW()),
       ('650e8400-e29b-41d4-a716-446655440006', '550e8400-e29b-41d4-a716-446655440006',
        'f6g7h8i9j0k1l2m3n4o5p6q7r8s9t0u1v2w3x4y5z6a7b8c9d0e1f2g3', '192.168.1.105',
        'Mozilla/5.0 (iPad; CPU OS 17_0 like Mac OS X) Safari/604.1', DATE_ADD(NOW(), INTERVAL 30 DAY), NOW(), 0, NOW(),
        NOW()),
       ('650e8400-e29b-41d4-a716-446655440007', '550e8400-e29b-41d4-a716-446655440007',
        'g7h8i9j0k1l2m3n4o5p6q7r8s9t0u1v2w3x4y5z6a7b8c9d0e1f2g3h4', '192.168.1.106',
        'Mozilla/5.0 (X11; Linux x86_64) Chrome/120.0.0.0', DATE_ADD(NOW(), INTERVAL 30 DAY), NOW(), 0, NOW(), NOW()),
       ('650e8400-e29b-41d4-a716-446655440008', '550e8400-e29b-41d4-a716-446655440008',
        'h8i9j0k1l2m3n4o5p6q7r8s9t0u1v2w3x4y5z6a7b8c9d0e1f2g3h4i5', '192.168.1.107',
        'Mozilla/5.0 (Windows NT 10.0; Win64; x64) Edge/120.0.0.0', DATE_ADD(NOW(), INTERVAL 30 DAY), NOW(), 0, NOW(),
        NOW()),
       ('650e8400-e29b-41d4-a716-446655440009', '550e8400-e29b-41d4-a716-446655440009',
        'i9j0k1l2m3n4o5p6q7r8s9t0u1v2w3x4y5z6a7b8c9d0e1f2g3h4i5j6', '192.168.1.108',
        'Mozilla/5.0 (Linux; Android 12) Chrome/119.0.0.0 Mobile', DATE_ADD(NOW(), INTERVAL 30 DAY), NOW(), 0, NOW(),
        NOW()),
       ('650e8400-e29b-41d4-a716-446655440010', '550e8400-e29b-41d4-a716-446655440010',
        'j0k1l2m3n4o5p6q7r8s9t0u1v2w3x4y5z6a7b8c9d0e1f2g3h4i5j6k7', '192.168.1.109',
        'Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) Chrome/120.0.0.0', DATE_ADD(NOW(), INTERVAL 30 DAY), NOW(), 0,
        NOW(), NOW());

-- ============================================
-- 7. ACTIVITY_LOGS (10 records)
-- ============================================
INSERT INTO activity_logs (id, user_id, action_type, target_entity_type, target_entity_id, ip_address, user_agent,
                           details, created_at)
VALUES (1, '550e8400-e29b-41d4-a716-446655440001', 'LOGIN', NULL, NULL, '192.168.1.100', 'Chrome/120.0.0.0',
        'Admin logged in successfully', DATE_SUB(NOW(), INTERVAL 1 HOUR)),
       (2, '550e8400-e29b-41d4-a716-446655440002', 'CREATE_POST', 'POST', '750e8400-e29b-41d4-a716-446655440001',
        '192.168.1.101', 'Safari/604.1', 'Created new post about AI', DATE_SUB(NOW(), INTERVAL 2 HOUR)),
       (3, '550e8400-e29b-41d4-a716-446655440003', 'LIKE_POST', 'POST', '750e8400-e29b-41d4-a716-446655440001',
        '192.168.1.102', 'Safari/605.1.15', 'Liked post about AI', DATE_SUB(NOW(), INTERVAL 3 HOUR)),
       (4, '550e8400-e29b-41d4-a716-446655440004', 'COMMENT', 'POST', '750e8400-e29b-41d4-a716-446655440002',
        '192.168.1.103', 'Chrome/120.0.0.0', 'Commented on data science post', DATE_SUB(NOW(), INTERVAL 4 HOUR)),
       (5, '550e8400-e29b-41d4-a716-446655440005', 'SHARE_POST', 'POST', '750e8400-e29b-41d4-a716-446655440003',
        '192.168.1.104', 'Firefox/121.0', 'Shared web development post', DATE_SUB(NOW(), INTERVAL 5 HOUR)),
       (6, '550e8400-e29b-41d4-a716-446655440006', 'FOLLOW_USER', 'USER', '550e8400-e29b-41d4-a716-446655440002',
        '192.168.1.105', 'Safari/604.1', 'Followed user', DATE_SUB(NOW(), INTERVAL 6 HOUR)),
       (7, '550e8400-e29b-41d4-a716-446655440007', 'UPDATE_PROFILE', 'USER', '550e8400-e29b-41d4-a716-446655440007',
        '192.168.1.106', 'Chrome/120.0.0.0', 'Updated profile information', DATE_SUB(NOW(), INTERVAL 7 HOUR)),
       (8, '550e8400-e29b-41d4-a716-446655440008', 'EARN_BADGE', 'BADGE', '1', '192.168.1.107', 'Edge/120.0.0.0',
        'Earned First Post badge', DATE_SUB(NOW(), INTERVAL 8 HOUR)),
       (9, '550e8400-e29b-41d4-a716-446655440009', 'REPORT_POST', 'POST', '750e8400-e29b-41d4-a716-446655440005',
        '192.168.1.108', 'Chrome/119.0.0.0', 'Reported inappropriate content', DATE_SUB(NOW(), INTERVAL 9 HOUR)),
       (10, '550e8400-e29b-41d4-a716-446655440010', 'LOGIN', NULL, NULL, '192.168.1.109', 'Chrome/120.0.0.0',
        'User logged in', DATE_SUB(NOW(), INTERVAL 10 HOUR));

-- ============================================
-- 8. TAGS (10 records)
-- ============================================
INSERT INTO tags (id, name, slug, description, icon_url, post_count, created_at, updated_at)
VALUES (1, 'Trí tuệ nhân tạo', 'tri-tue-nhan-tao', 'Tất cả về AI, Machine Learning, Deep Learning',
        'https://cdn-icons-png.flaticon.com/512/4712/4712027.png', 45, NOW(), NOW()),
       (2, 'Web Development', 'web-development', 'HTML, CSS, JavaScript, React, Vue, Angular',
        'https://cdn-icons-png.flaticon.com/512/1005/1005141.png', 68, NOW(), NOW()),
       (3, 'Mobile App', 'mobile-app', 'iOS, Android, Flutter, React Native',
        'https://cdn-icons-png.flaticon.com/512/2335/2335265.png', 32, NOW(), NOW()),
       (4, 'Data Science', 'data-science', 'Phân tích dữ liệu, Big Data, Python',
        'https://cdn-icons-png.flaticon.com/512/2920/2920277.png', 52, NOW(), NOW()),
       (5, 'Cybersecurity', 'cybersecurity', 'Bảo mật thông tin, Ethical Hacking',
        'https://cdn-icons-png.flaticon.com/512/2913/2913133.png', 28, NOW(), NOW()),
       (6, 'Cloud Computing', 'cloud-computing', 'AWS, Azure, Google Cloud',
        'https://cdn-icons-png.flaticon.com/512/4215/4215831.png', 38, NOW(), NOW()),
       (7, 'DevOps', 'devops', 'CI/CD, Docker, Kubernetes', 'https://cdn-icons-png.flaticon.com/512/919/919827.png', 24,
        NOW(), NOW()),
       (8, 'UI/UX Design', 'ui-ux-design', 'Thiết kế giao diện và trải nghiệm người dùng',
        'https://cdn-icons-png.flaticon.com/512/3406/3406886.png', 41, NOW(), NOW()),
       (9, 'Database', 'database', 'SQL, NoSQL, MongoDB, PostgreSQL',
        'https://cdn-icons-png.flaticon.com/512/4299/4299835.png', 36, NOW(), NOW()),
       (10, 'Blockchain', 'blockchain', 'Cryptocurrency, Smart Contracts, Web3',
        'https://cdn-icons-png.flaticon.com/512/2885/2885454.png', 19, NOW(), NOW());

-- ============================================
-- 9. POSTS (10 records)
-- ============================================
INSERT INTO posts (id, user_id, title, slug, content, category, thumbnail_url, post_type, status, view_count, is_pinned,
                   published_at, created_at, updated_at)
VALUES ('750e8400-e29b-41d4-a716-446655440001', '550e8400-e29b-41d4-a716-446655440002',
        'Giới thiệu về Machine Learning cơ bản', 'gioi-thieu-ve-machine-learning-co-ban',
        'Machine Learning là một nhánh của trí tuệ nhân tạo cho phép máy tính học từ dữ liệu mà không cần lập trình cụ thể. Trong bài viết này, chúng ta sẽ tìm hiểu về các khái niệm cơ bản...',
        'Tutorial', 'https://images.unsplash.com/photo-1555949963-aa79dcee981c?w=800', 'TEXT', 'PUBLISHED', 523, 1,
        NOW(), DATE_SUB(NOW(), INTERVAL 2 DAY), NOW()),
       ('750e8400-e29b-41d4-a716-446655440002', '550e8400-e29b-41d4-a716-446655440003',
        'Top 10 thư viện Python cho Data Science', 'top-10-thu-vien-python-cho-data-science',
        'Python là ngôn ngữ phổ biến nhất trong Data Science. Hãy cùng khám phá 10 thư viện quan trọng: NumPy, Pandas, Matplotlib, Scikit-learn...',
        'Guide', 'https://images.unsplash.com/photo-1526374965328-7f61d4dc18c5?w=800', 'TEXT', 'PUBLISHED', 412, 0,
        NOW(), DATE_SUB(NOW(), INTERVAL 3 DAY), NOW()),
       ('750e8400-e29b-41d4-a716-446655440003', '550e8400-e29b-41d4-a716-446655440004',
        'Làm thế nào để trở thành Full-stack Developer', 'lam-the-nao-de-tro-thanh-full-stack-developer',
        'Full-stack developer là người có khả năng làm việc với cả frontend và backend. Roadmap chi tiết từ cơ bản đến nâng cao...',
        'Career', 'https://images.unsplash.com/photo-1498050108023-c5249f4df085?w=800', 'TEXT', 'PUBLISHED', 678, 0,
        NOW(), DATE_SUB(NOW(), INTERVAL 4 DAY), NOW()),
       ('750e8400-e29b-41d4-a716-446655440004', '550e8400-e29b-41d4-a716-446655440005',
        'React vs Vue: Nên chọn framework nào?', 'react-vs-vue-nen-chon-framework-nao',
        'So sánh chi tiết giữa React và Vue về hiệu năng, cộng đồng, ecosystem và khả năng mở rộng...', 'Comparison',
        'https://images.unsplash.com/photo-1633356122544-f134324a6cee?w=800', 'TEXT', 'PUBLISHED', 891, 0, NOW(),
        DATE_SUB(NOW(), INTERVAL 5 DAY), NOW()),
       ('750e8400-e29b-41d4-a716-446655440005', '550e8400-e29b-41d4-a716-446655440006',
        'Flutter: Build beautiful native apps', 'flutter-build-beautiful-native-apps',
        'Flutter đang trở thành lựa chọn hàng đầu cho cross-platform mobile development. Tìm hiểu tại sao...',
        'Tutorial', 'https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c?w=800', 'IMAGE', 'PUBLISHED', 345, 0,
        NOW(), DATE_SUB(NOW(), INTERVAL 6 DAY), NOW()),
       ('750e8400-e29b-41d4-a716-446655440006', '550e8400-e29b-41d4-a716-446655440007',
        'Bảo mật web application: Best practices', 'bao-mat-web-application-best-practices',
        'Tìm hiểu các kỹ thuật bảo mật quan trọng: SQL Injection, XSS, CSRF và cách phòng chống...', 'Security',
        'https://images.unsplash.com/photo-1563013544-824ae1b704d3?w=800', 'TEXT', 'PUBLISHED', 567, 0, NOW(),
        DATE_SUB(NOW(), INTERVAL 7 DAY), NOW()),
       ('750e8400-e29b-41d4-a716-446655440007', '550e8400-e29b-41d4-a716-446655440008',
        'Docker và Kubernetes cho người mới bắt đầu', 'docker-va-kubernetes-cho-nguoi-moi-bat-dau',
        'Hướng dẫn từng bước để bắt đầu với containerization và orchestration...', 'DevOps',
        'https://images.unsplash.com/photo-1605745341112-85968b19335b?w=800', 'TEXT', 'PUBLISHED', 432, 0, NOW(),
        DATE_SUB(NOW(), INTERVAL 8 DAY), NOW()),
       ('750e8400-e29b-41d4-a716-446655440008', '550e8400-e29b-41d4-a716-446655440009',
        'Database Design: Normalized vs Denormalized', 'database-design-normalized-vs-denormalized',
        'Khi nào nên sử dụng normalized design và khi nào nên denormalize...', 'Database',
        'https://images.unsplash.com/photo-1544383835-bda2bc66a55d?w=800', 'TEXT', 'PUBLISHED', 298, 0, NOW(),
        DATE_SUB(NOW(), INTERVAL 9 DAY), NOW()),
       ('750e8400-e29b-41d4-a716-446655440009', '550e8400-e29b-41d4-a716-446655440010', 'UI/UX Trends 2025',
        'ui-ux-trends-2025', 'Các xu hướng thiết kế mới nhất: Glassmorphism, Neumorphism, Dark Mode...', 'Design',
        'https://images.unsplash.com/photo-1561070791-2526d30994b5?w=800', 'IMAGE', 'PUBLISHED', 756, 0, NOW(),
        DATE_SUB(NOW(), INTERVAL 10 DAY), NOW()),
       ('750e8400-e29b-41d4-a716-446655440010', '550e8400-e29b-41d4-a716-446655440002',
        'Blockchain và tương lai của Web3', 'blockchain-va-tuong-lai-cua-web3',
        'Khám phá tiềm năng của blockchain trong việc xây dựng internet thế hệ mới...', 'Blockchain',
        'https://images.unsplash.com/photo-1639762681485-074b7f938ba0?w=800', 'TEXT', 'PUBLISHED', 623, 0, NOW(),
        DATE_SUB(NOW(), INTERVAL 11 DAY), NOW());

-- ============================================
-- 10. POST_MEDIA (10 records)
-- ============================================
INSERT INTO post_media (id, post_id, url, thumbnail_url, media_type, order_index, created_at, updated_at)
VALUES ('850e8400-e29b-41d4-a716-446655440001', '750e8400-e29b-41d4-a716-446655440005',
        'https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c?w=1200',
        'https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c?w=400', 'IMAGE', 1, NOW(), NOW()),
       ('850e8400-e29b-41d4-a716-446655440002', '750e8400-e29b-41d4-a716-446655440005',
        'https://images.unsplash.com/photo-1551650975-87deedd944c3?w=1200',
        'https://images.unsplash.com/photo-1551650975-87deedd944c3?w=400', 'IMAGE', 2, NOW(), NOW()),
       ('850e8400-e29b-41d4-a716-446655440003', '750e8400-e29b-41d4-a716-446655440009',
        'https://images.unsplash.com/photo-1561070791-2526d30994b5?w=1200',
        'https://images.unsplash.com/photo-1561070791-2526d30994b5?w=400', 'IMAGE', 1, NOW(), NOW()),
       ('850e8400-e29b-41d4-a716-446655440004', '750e8400-e29b-41d4-a716-446655440009',
        'https://images.unsplash.com/photo-1586717791821-3f44a563fa4c?w=1200',
        'https://images.unsplash.com/photo-1586717791821-3f44a563fa4c?w=400', 'IMAGE', 2, NOW(), NOW()),
       ('850e8400-e29b-41d4-a716-446655440005', '750e8400-e29b-41d4-a716-446655440009',
        'https://images.unsplash.com/photo-1545235617-9465d2a55698?w=1200',
        'https://images.unsplash.com/photo-1545235617-9465d2a55698?w=400', 'IMAGE', 3, NOW(), NOW()),
       ('850e8400-e29b-41d4-a716-446655440006', '750e8400-e29b-41d4-a716-446655440001',
        'https://www.youtube.com/watch?v=dQw4w9WgXcQ', 'https://img.youtube.com/vi/dQw4w9WgXcQ/maxresdefault.jpg',
        'VIDEO', 1, NOW(), NOW()),
       ('850e8400-e29b-41d4-a716-446655440007', '750e8400-e29b-41d4-a716-446655440003',
        'https://drive.google.com/file/d/sample-roadmap.pdf', 'https://cdn-icons-png.flaticon.com/512/337/337946.png',
        'DOCUMENT', 1, NOW(), NOW()),
       ('850e8400-e29b-41d4-a716-446655440008', '750e8400-e29b-41d4-a716-446655440004',
        'https://images.unsplash.com/photo-1633356122544-f134324a6cee?w=1200',
        'https://images.unsplash.com/photo-1633356122544-f134324a6cee?w=400', 'IMAGE', 1, NOW(), NOW()),
       ('850e8400-e29b-41d4-a716-446655440009', '750e8400-e29b-41d4-a716-446655440006',
        'https://images.unsplash.com/photo-1563013544-824ae1b704d3?w=1200',
        'https://images.unsplash.com/photo-1563013544-824ae1b704d3?w=400', 'IMAGE', 1, NOW(), NOW()),
       ('850e8400-e29b-41d4-a716-446655440010', '750e8400-e29b-41d4-a716-446655440007',
        'https://images.unsplash.com/photo-1605745341112-85968b19335b?w=1200',
        'https://images.unsplash.com/photo-1605745341112-85968b19335b?w=400', 'IMAGE', 1, NOW(), NOW());

-- ============================================
-- 11. POST_TAGS (10 records)
-- ============================================
INSERT INTO post_tags (post_id, tag_id, created_at, updated_at)
VALUES ('750e8400-e29b-41d4-a716-446655440001', 1, NOW(), NOW()),
       ('750e8400-e29b-41d4-a716-446655440001', 4, NOW(), NOW()),
       ('750e8400-e29b-41d4-a716-446655440002', 4, NOW(), NOW()),
       ('750e8400-e29b-41d4-a716-446655440003', 2, NOW(), NOW()),
       ('750e8400-e29b-41d4-a716-446655440004', 2, NOW(), NOW()),
       ('750e8400-e29b-41d4-a716-446655440005', 3, NOW(), NOW()),
       ('750e8400-e29b-41d4-a716-446655440006', 5, NOW(), NOW()),
       ('750e8400-e29b-41d4-a716-446655440007', 7, NOW(), NOW()),
       ('750e8400-e29b-41d4-a716-446655440008', 9, NOW(), NOW()),
       ('750e8400-e29b-41d4-a716-446655440009', 8, NOW(), NOW());

-- ============================================
-- 12. COMMENTS (10 records)
-- ============================================
INSERT INTO comments (id, post_id, user_id, parent_comment_id, content, created_at, updated_at)
VALUES ('950e8400-e29b-41d4-a716-446655440001', '750e8400-e29b-41d4-a716-446655440001',
        '550e8400-e29b-41d4-a716-446655440003', NULL,
        'Bài viết rất hữu ích! Mình đang học ML và thấy giải thích rất dễ hiểu.', DATE_SUB(NOW(), INTERVAL 1 DAY),
        NOW()),
       ('950e8400-e29b-41d4-a716-446655440002', '750e8400-e29b-41d4-a716-446655440001',
        '550e8400-e29b-41d4-a716-446655440004', '950e8400-e29b-41d4-a716-446655440001',
        'Mình cũng vậy! Bạn có thể giới thiệu thêm tài liệu không?', DATE_SUB(NOW(), INTERVAL 1 DAY), NOW()),
       ('950e8400-e29b-41d4-a716-446655440003', '750e8400-e29b-41d4-a716-446655440002',
        '550e8400-e29b-41d4-a716-446655440005', NULL,
        'Pandas và NumPy là must-have! Còn Scikit-learn thì quá tuyệt vời.', DATE_SUB(NOW(), INTERVAL 2 DAY), NOW()),
       ('950e8400-e29b-41d4-a716-446655440004', '750e8400-e29b-41d4-a716-446655440003',
        '550e8400-e29b-41d4-a716-446655440006', NULL, 'Roadmap này rất chi tiết. Cảm ơn tác giả đã chia sẻ!',
        DATE_SUB(NOW(), INTERVAL 3 DAY), NOW()),
       ('950e8400-e29b-41d4-a716-446655440005', '750e8400-e29b-41d4-a716-446655440004',
        '550e8400-e29b-41d4-a716-446655440007', NULL,
        'React có ecosystem lớn hơn nhưng Vue thì dễ học hơn cho người mới.', DATE_SUB(NOW(), INTERVAL 4 DAY), NOW()),
       ('950e8400-e29b-41d4-a716-446655440006', '750e8400-e29b-41d4-a716-446655440004',
        '550e8400-e29b-41d4-a716-446655440008', '950e8400-e29b-41d4-a716-446655440005',
        'Đồng ý! Vue có learning curve thấp hơn nhiều.', DATE_SUB(NOW(), INTERVAL 4 DAY), NOW()),
       ('950e8400-e29b-41d4-a716-446655440007', '750e8400-e29b-41d4-a716-446655440005',
        '550e8400-e29b-41d4-a716-446655440009', NULL, 'Flutter đang rất hot đấy! Mình đã build được vài app rồi.',
        DATE_SUB(NOW(), INTERVAL 5 DAY), NOW()),
       ('950e8400-e29b-41d4-a716-446655440008', '750e8400-e29b-41d4-a716-446655440006',
        '550e8400-e29b-41d4-a716-446655440010', NULL, 'Security là vấn đề quan trọng nhất! Cảm ơn bài viết.',
        DATE_SUB(NOW(), INTERVAL 6 DAY), NOW()),
       ('950e8400-e29b-41d4-a716-446655440009', '750e8400-e29b-41d4-a716-446655440007',
        '550e8400-e29b-41d4-a716-446655440002', NULL,
        'Docker thay đổi game hoàn toàn! DevOps trở nên dễ dàng hơn nhiều.', DATE_SUB(NOW(), INTERVAL 7 DAY), NOW()),
       ('950e8400-e29b-41d4-a716-446655440010', '750e8400-e29b-41d4-a716-446655440008',
        '550e8400-e29b-41d4-a716-446655440003', NULL,
        'Denormalization cần cân nhắc kỹ trade-off giữa performance và consistency.', DATE_SUB(NOW(), INTERVAL 8 DAY),
        NOW());

-- ============================================
-- 13. LIKES (10 records)
-- ============================================
INSERT INTO likes (id, user_id, post_id, comment_id, created_at, updated_at)
VALUES ('a50e8400-e29b-41d4-a716-446655440001', '550e8400-e29b-41d4-a716-446655440003',
        '750e8400-e29b-41d4-a716-446655440001', NULL, DATE_SUB(NOW(), INTERVAL 1 DAY), NOW()),
       ('a50e8400-e29b-41d4-a716-446655440002', '550e8400-e29b-41d4-a716-446655440004',
        '750e8400-e29b-41d4-a716-446655440001', NULL, DATE_SUB(NOW(), INTERVAL 1 DAY), NOW()),
       ('a50e8400-e29b-41d4-a716-446655440003', '550e8400-e29b-41d4-a716-446655440005',
        '750e8400-e29b-41d4-a716-446655440002', NULL, DATE_SUB(NOW(), INTERVAL 2 DAY), NOW()),
       ('a50e8400-e29b-41d4-a716-446655440004', '550e8400-e29b-41d4-a716-446655440006',
        '750e8400-e29b-41d4-a716-446655440003', NULL, DATE_SUB(NOW(), INTERVAL 3 DAY), NOW()),
       ('a50e8400-e29b-41d4-a716-446655440005', '550e8400-e29b-41d4-a716-446655440007',
        '750e8400-e29b-41d4-a716-446655440004', NULL, DATE_SUB(NOW(), INTERVAL 4 DAY), NOW()),
       ('a50e8400-e29b-41d4-a716-446655440006', '550e8400-e29b-41d4-a716-446655440008', NULL,
        '950e8400-e29b-41d4-a716-446655440001', DATE_SUB(NOW(), INTERVAL 1 DAY), NOW()),
       ('a50e8400-e29b-41d4-a716-446655440007', '550e8400-e29b-41d4-a716-446655440009', NULL,
        '950e8400-e29b-41d4-a716-446655440003', DATE_SUB(NOW(), INTERVAL 2 DAY), NOW()),
       ('a50e8400-e29b-41d4-a716-446655440008', '550e8400-e29b-41d4-a716-446655440010', NULL,
        '950e8400-e29b-41d4-a716-446655440005', DATE_SUB(NOW(), INTERVAL 4 DAY), NOW()),
       ('a50e8400-e29b-41d4-a716-446655440009', '550e8400-e29b-41d4-a716-446655440002',
        '750e8400-e29b-41d4-a716-446655440005', NULL, DATE_SUB(NOW(), INTERVAL 5 DAY), NOW()),
       ('a50e8400-e29b-41d4-a716-446655440010', '550e8400-e29b-41d4-a716-446655440003',
        '750e8400-e29b-41d4-a716-446655440006', NULL, DATE_SUB(NOW(), INTERVAL 6 DAY), NOW());

-- ============================================
-- 14. SHARES (10 records)
-- ============================================
INSERT INTO shares (id, user_id, post_id, platform, shared_at, created_at, updated_at)
VALUES ('b50e8400-e29b-41d4-a716-446655440001', '550e8400-e29b-41d4-a716-446655440003',
        '750e8400-e29b-41d4-a716-446655440001', 'Facebook', DATE_SUB(NOW(), INTERVAL 1 DAY), NOW(), NOW()),
       ('b50e8400-e29b-41d4-a716-446655440002', '550e8400-e29b-41d4-a716-446655440004',
        '750e8400-e29b-41d4-a716-446655440002', 'Twitter', DATE_SUB(NOW(), INTERVAL 2 DAY), NOW(), NOW()),
       ('b50e8400-e29b-41d4-a716-446655440003', '550e8400-e29b-41d4-a716-446655440005',
        '750e8400-e29b-41d4-a716-446655440003', 'LinkedIn', DATE_SUB(NOW(), INTERVAL 3 DAY), NOW(), NOW()),
       ('b50e8400-e29b-41d4-a716-446655440004', '550e8400-e29b-41d4-a716-446655440006',
        '750e8400-e29b-41d4-a716-446655440004', 'Facebook', DATE_SUB(NOW(), INTERVAL 4 DAY), NOW(), NOW()),
       ('b50e8400-e29b-41d4-a716-446655440005', '550e8400-e29b-41d4-a716-446655440007',
        '750e8400-e29b-41d4-a716-446655440005', 'Twitter', DATE_SUB(NOW(), INTERVAL 5 DAY), NOW(), NOW()),
       ('b50e8400-e29b-41d4-a716-446655440006', '550e8400-e29b-41d4-a716-446655440008',
        '750e8400-e29b-41d4-a716-446655440006', 'LinkedIn', DATE_SUB(NOW(), INTERVAL 6 DAY), NOW(), NOW()),
       ('b50e8400-e29b-41d4-a716-446655440007', '550e8400-e29b-41d4-a716-446655440009',
        '750e8400-e29b-41d4-a716-446655440007', 'Telegram', DATE_SUB(NOW(), INTERVAL 7 DAY), NOW(), NOW()),
       ('b50e8400-e29b-41d4-a716-446655440008', '550e8400-e29b-41d4-a716-446655440010',
        '750e8400-e29b-41d4-a716-446655440008', 'Facebook', DATE_SUB(NOW(), INTERVAL 8 DAY), NOW(), NOW()),
       ('b50e8400-e29b-41d4-a716-446655440009', '550e8400-e29b-41d4-a716-446655440002',
        '750e8400-e29b-41d4-a716-446655440009', 'Instagram', DATE_SUB(NOW(), INTERVAL 9 DAY), NOW(), NOW()),
       ('b50e8400-e29b-41d4-a716-446655440010', '550e8400-e29b-41d4-a716-446655440003',
        '750e8400-e29b-41d4-a716-446655440010', 'WhatsApp', DATE_SUB(NOW(), INTERVAL 10 DAY), NOW(), NOW());

-- ============================================
-- 15. FOLLOWERS (10 records)
-- ============================================
INSERT INTO followers (follower_id, following_id, followed_at, created_at, updated_at)
VALUES ('550e8400-e29b-41d4-a716-446655440003', '550e8400-e29b-41d4-a716-446655440002', DATE_SUB(NOW(), INTERVAL 5 DAY),
        NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440004', '550e8400-e29b-41d4-a716-446655440002', DATE_SUB(NOW(), INTERVAL 6 DAY),
        NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440005', '550e8400-e29b-41d4-a716-446655440002', DATE_SUB(NOW(), INTERVAL 7 DAY),
        NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440006', '550e8400-e29b-41d4-a716-446655440003', DATE_SUB(NOW(), INTERVAL 8 DAY),
        NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440007', '550e8400-e29b-41d4-a716-446655440003', DATE_SUB(NOW(), INTERVAL 9 DAY),
        NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440008', '550e8400-e29b-41d4-a716-446655440004',
        DATE_SUB(NOW(), INTERVAL 10 DAY), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440009', '550e8400-e29b-41d4-a716-446655440005',
        DATE_SUB(NOW(), INTERVAL 11 DAY), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440010', '550e8400-e29b-41d4-a716-446655440006',
        DATE_SUB(NOW(), INTERVAL 12 DAY), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440002', '550e8400-e29b-41d4-a716-446655440007',
        DATE_SUB(NOW(), INTERVAL 13 DAY), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440003', '550e8400-e29b-41d4-a716-446655440008',
        DATE_SUB(NOW(), INTERVAL 14 DAY), NOW(), NOW());

-- ============================================
-- 16. BADGES (10 records)
-- ============================================
INSERT INTO badges (id, name, slug, description, icon_url, criteria_type, criteria_value, created_at, updated_at)
VALUES (1, 'Người Mới', 'nguoi-moi', 'Chào mừng đến với cộng đồng!',
        'https://cdn-icons-png.flaticon.com/512/3588/3588435.png', 'REGISTRATION', 1, NOW(), NOW()),
       (2, 'Bài Viết Đầu Tiên', 'bai-viet-dau-tien', 'Đã đăng bài viết đầu tiên',
        'https://cdn-icons-png.flaticon.com/512/3588/3588592.png', 'POST_COUNT', 1, NOW(), NOW()),
       (3, 'Người Viết Xuất Sắc', 'nguoi-viet-xuat-sac', 'Đã đăng 10 bài viết',
        'https://cdn-icons-png.flaticon.com/512/3135/3135715.png', 'POST_COUNT', 10, NOW(), NOW()),
       (4, 'Người Bình Luận', 'nguoi-binh-luan', 'Đã bình luận 50 lần',
        'https://cdn-icons-png.flaticon.com/512/2593/2593491.png', 'COMMENT_COUNT', 50, NOW(), NOW()),
       (5, 'Người Có Tầm Ảnh Hưởng', 'nguoi-co-tam-anh-huong', 'Có 100 người theo dõi',
        'https://cdn-icons-png.flaticon.com/512/3588/3588456.png', 'FOLLOWER_COUNT', 100, NOW(), NOW()),
       (6, 'Chuyên Gia AI', 'chuyen-gia-ai', 'Đã đăng 5 bài về AI',
        'https://cdn-icons-png.flaticon.com/512/4712/4712109.png', 'TAG_POST_COUNT', 5, NOW(), NOW()),
       (7, 'Web Master', 'web-master', 'Đã đăng 5 bài về Web Development',
        'https://cdn-icons-png.flaticon.com/512/1005/1005141.png', 'TAG_POST_COUNT', 5, NOW(), NOW()),
       (8, 'Điểm Cao', 'diem-cao', 'Đạt 1000 điểm', 'https://cdn-icons-png.flaticon.com/512/3588/3588314.png',
        'TOTAL_POINTS', 1000, NOW(), NOW()),
       (9, 'Hoạt Động Tích Cực', 'hoat-dong-tich-cuc', 'Hoạt động 30 ngày liên tục',
        'https://cdn-icons-png.flaticon.com/512/2936/2936719.png', 'ACTIVE_DAYS', 30, NOW(), NOW()),
       (10, 'Supporter', 'supporter', 'Đã like 100 bài viết', 'https://cdn-icons-png.flaticon.com/512/2589/2589175.png',
        'LIKE_COUNT', 100, NOW(), NOW());

-- ============================================
-- 17. USER_BADGES (10 records)
-- ============================================
INSERT INTO user_badges (user_id, badge_id, earned_at, created_at, updated_at)
VALUES ('550e8400-e29b-41d4-a716-446655440002', 1, DATE_SUB(NOW(), INTERVAL 30 DAY), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440002', 2, DATE_SUB(NOW(), INTERVAL 28 DAY), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440002', 3, DATE_SUB(NOW(), INTERVAL 15 DAY), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440002', 8, DATE_SUB(NOW(), INTERVAL 10 DAY), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440003', 1, DATE_SUB(NOW(), INTERVAL 25 DAY), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440003', 2, DATE_SUB(NOW(), INTERVAL 23 DAY), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440004', 1, DATE_SUB(NOW(), INTERVAL 20 DAY), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440005', 1, DATE_SUB(NOW(), INTERVAL 18 DAY), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440006', 1, DATE_SUB(NOW(), INTERVAL 16 DAY), NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440007', 1, DATE_SUB(NOW(), INTERVAL 14 DAY), NOW(), NOW());

-- ============================================
-- 18. POINT_TRANSACTIONS (10 records)
-- ============================================
INSERT INTO point_transactions (id, user_id, points_change, action_type, related_entity_type, related_entity_id,
                                created_at)
VALUES (1, '550e8400-e29b-41d4-a716-446655440002', 100, 'CREATE_POST', 'POST', '750e8400-e29b-41d4-a716-446655440001',
        DATE_SUB(NOW(), INTERVAL 2 DAY)),
       (2, '550e8400-e29b-41d4-a716-446655440002', 50, 'RECEIVE_LIKE', 'POST', '750e8400-e29b-41d4-a716-446655440001',
        DATE_SUB(NOW(), INTERVAL 1 DAY)),
       (3, '550e8400-e29b-41d4-a716-446655440003', 100, 'CREATE_POST', 'POST', '750e8400-e29b-41d4-a716-446655440002',
        DATE_SUB(NOW(), INTERVAL 3 DAY)),
       (4, '550e8400-e29b-41d4-a716-446655440003', 10, 'CREATE_COMMENT', 'COMMENT',
        '950e8400-e29b-41d4-a716-446655440001', DATE_SUB(NOW(), INTERVAL 3 DAY)),
       (5, '550e8400-e29b-41d4-a716-446655440004', 100, 'CREATE_POST', 'POST', '750e8400-e29b-41d4-a716-446655440003',
        DATE_SUB(NOW(), INTERVAL 4 DAY)),
       (6, '550e8400-e29b-41d4-a716-446655440005', 100, 'CREATE_POST', 'POST', '750e8400-e29b-41d4-a716-446655440004',
        DATE_SUB(NOW(), INTERVAL 5 DAY)),
       (7, '550e8400-e29b-41d4-a716-446655440006', 100, 'CREATE_POST', 'POST', '750e8400-e29b-41d4-a716-446655440005',
        DATE_SUB(NOW(), INTERVAL 6 DAY)),
       (8, '550e8400-e29b-41d4-a716-446655440007', 10, 'FOLLOW_USER', 'USER', '550e8400-e29b-41d4-a716-446655440002',
        DATE_SUB(NOW(), INTERVAL 7 DAY)),
       (9, '550e8400-e29b-41d4-a716-446655440008', 15, 'LIKE_POST', 'POST', '750e8400-e29b-41d4-a716-446655440006',
        DATE_SUB(NOW(), INTERVAL 8 DAY)),
       (10, '550e8400-e29b-41d4-a716-446655440009', 100, 'CREATE_POST', 'POST', '750e8400-e29b-41d4-a716-446655440008',
        DATE_SUB(NOW(), INTERVAL 9 DAY));

-- ============================================
-- 19. USER_TAGS (10 records)
-- ============================================
INSERT INTO user_tags (user_id, tag_id, created_at, updated_at)
VALUES ('550e8400-e29b-41d4-a716-446655440002', 1, NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440002', 2, NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440003', 1, NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440003', 4, NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440004', 4, NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440005', 2, NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440006', 3, NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440007', 5, NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440008', 7, NOW(), NOW()),
       ('550e8400-e29b-41d4-a716-446655440009', 8, NOW(), NOW());

-- ============================================
-- 20. NOTIFICATIONS (10 records)
-- ============================================
INSERT INTO notifications (id, user_id, sender_id, type, content, related_entity_type, related_entity_id, is_read,
                           created_at, updated_at)
VALUES ('c50e8400-e29b-41d4-a716-446655440001', '550e8400-e29b-41d4-a716-446655440002',
        '550e8400-e29b-41d4-a716-446655440003', 'LIKE', 'Người dùng đã thích bài viết của bạn', 'POST',
        '750e8400-e29b-41d4-a716-446655440001', 1, DATE_SUB(NOW(), INTERVAL 1 DAY), NOW()),
       ('c50e8400-e29b-41d4-a716-446655440002', '550e8400-e29b-41d4-a716-446655440002',
        '550e8400-e29b-41d4-a716-446655440004', 'COMMENT', 'Người dùng đã bình luận trên bài viết của bạn', 'POST',
        '750e8400-e29b-41d4-a716-446655440001', 1, DATE_SUB(NOW(), INTERVAL 1 DAY), NOW()),
       ('c50e8400-e29b-41d4-a716-446655440003', '550e8400-e29b-41d4-a716-446655440003',
        '550e8400-e29b-41d4-a716-446655440002', 'FOLLOW', 'Người dùng đã theo dõi bạn', 'USER',
        '550e8400-e29b-41d4-a716-446655440002', 1, DATE_SUB(NOW(), INTERVAL 2 DAY), NOW()),
       ('c50e8400-e29b-41d4-a716-446655440004', '550e8400-e29b-41d4-a716-446655440004',
        '550e8400-e29b-41d4-a716-446655440005', 'LIKE', 'Người dùng đã thích bài viết của bạn', 'POST',
        '750e8400-e29b-41d4-a716-446655440003', 0, DATE_SUB(NOW(), INTERVAL 2 DAY), NOW()),
       ('c50e8400-e29b-41d4-a716-446655440005', '550e8400-e29b-41d4-a716-446655440005',
        '550e8400-e29b-41d4-a716-446655440006', 'COMMENT', 'Người dùng đã bình luận trên bài viết của bạn', 'POST',
        '750e8400-e29b-41d4-a716-446655440003', 0, DATE_SUB(NOW(), INTERVAL 3 DAY), NOW()),
       ('c50e8400-e29b-41d4-a716-446655440006', '550e8400-e29b-41d4-a716-446655440006',
        '550e8400-e29b-41d4-a716-446655440007', 'FOLLOW', 'Người dùng đã theo dõi bạn', 'USER',
        '550e8400-e29b-41d4-a716-446655440007', 1, DATE_SUB(NOW(), INTERVAL 3 DAY), NOW()),
       ('c50e8400-e29b-41d4-a716-446655440007', '550e8400-e29b-41d4-a716-446655440007', NULL, 'BADGE',
        'Bạn đã nhận được huy hiệu Người Mới', 'BADGE', '1', 1, DATE_SUB(NOW(), INTERVAL 14 DAY), NOW()),
       ('c50e8400-e29b-41d4-a716-446655440008', '550e8400-e29b-41d4-a716-446655440008', NULL, 'BADGE',
        'Bạn đã nhận được huy hiệu Bài Viết Đầu Tiên', 'BADGE', '2', 1, DATE_SUB(NOW(), INTERVAL 12 DAY), NOW()),
       ('c50e8400-e29b-41d4-a716-446655440009', '550e8400-e29b-41d4-a716-446655440009',
        '550e8400-e29b-41d4-a716-446655440010', 'LIKE', 'Người dùng đã thích bài viết của bạn', 'POST',
        '750e8400-e29b-41d4-a716-446655440006', 0, DATE_SUB(NOW(), INTERVAL 4 DAY), NOW()),
       ('c50e8400-e29b-41d4-a716-446655440010', '550e8400-e29b-41d4-a716-446655440010',
        '550e8400-e29b-41d4-a716-446655440002', 'COMMENT', 'Người dùng đã bình luận trên bài viết của bạn', 'POST',
        '750e8400-e29b-41d4-a716-446655440009', 0, DATE_SUB(NOW(), INTERVAL 5 DAY), NOW());

-- ============================================
-- 21. REPORTS (10 records)
-- ============================================
INSERT INTO reports (id, reporter_user_id, reported_user_id, reported_post_id, reported_comment_id, reason, status,
                     resolver_admin_id, resolved_at, created_at, updated_at)
VALUES ('d50e8400-e29b-41d4-a716-446655440001', '550e8400-e29b-41d4-a716-446655440003', NULL,
        '750e8400-e29b-41d4-a716-446655440005', NULL, 'Nội dung không phù hợp với cộng đồng', 'PENDING', NULL, NULL,
        DATE_SUB(NOW(), INTERVAL 5 DAY), NOW()),
       ('d50e8400-e29b-41d4-a716-446655440002', '550e8400-e29b-41d4-a716-446655440004', NULL, NULL,
        '950e8400-e29b-41d4-a716-446655440003', 'Bình luận spam', 'RESOLVED', '550e8400-e29b-41d4-a716-446655440001',
        DATE_SUB(NOW(), INTERVAL 3 DAY), DATE_SUB(NOW(), INTERVAL 4 DAY), NOW()),
       ('d50e8400-e29b-41d4-a716-446655440003', '550e8400-e29b-41d4-a716-446655440005',
        '550e8400-e29b-41d4-a716-446655440008', NULL, NULL, 'Hành vi qu騷扰người dùng khác', 'RESOLVED',
        '550e8400-e29b-41d4-a716-446655440001', DATE_SUB(NOW(), INTERVAL 2 DAY), DATE_SUB(NOW(), INTERVAL 3 DAY),
        NOW()),
       ('d50e8400-e29b-41d4-a716-446655440004', '550e8400-e29b-41d4-a716-446655440006', NULL,
        '750e8400-e29b-41d4-a716-446655440007', NULL, 'Nội dung chứa thông tin sai lệch', 'PENDING', NULL, NULL,
        DATE_SUB(NOW(), INTERVAL 2 DAY), NOW()),
       ('d50e8400-e29b-41d4-a716-446655440005', '550e8400-e29b-41d4-a716-446655440007', NULL, NULL,
        '950e8400-e29b-41d4-a716-446655440007', 'Bình luận lăng mạ người khác', 'RESOLVED',
        '550e8400-e29b-41d4-a716-446655440001', DATE_SUB(NOW(), INTERVAL 1 DAY), DATE_SUB(NOW(), INTERVAL 2 DAY),
        NOW()),
       ('d50e8400-e29b-41d4-a716-446655440006', '550e8400-e29b-41d4-a716-446655440008', NULL,
        '750e8400-e29b-41d4-a716-446655440008', NULL, 'Nội dung quảng cáo trái phép', 'DISMISSED',
        '550e8400-e29b-41d4-a716-446655440001', DATE_SUB(NOW(), INTERVAL 1 DAY), DATE_SUB(NOW(), INTERVAL 3 DAY),
        NOW()),
       ('d50e8400-e29b-41d4-a716-446655440007', '550e8400-e29b-41d4-a716-446655440009',
        '550e8400-e29b-41d4-a716-446655440010', NULL, NULL, 'Chia sẻ thông tin cá nhân của người khác', 'PENDING', NULL,
        NULL, DATE_SUB(NOW(), INTERVAL 1 DAY), NOW()),
       ('d50e8400-e29b-41d4-a716-446655440008', '550e8400-e29b-41d4-a716-446655440010', NULL, NULL,
        '950e8400-e29b-41d4-a716-446655440009', 'Bình luận có nội dung phân biệt đối xử', 'RESOLVED',
        '550e8400-e29b-41d4-a716-446655440001', DATE_SUB(NOW(), INTERVAL 6 HOUR), DATE_SUB(NOW(), INTERVAL 1 DAY),
        NOW()),
       ('d50e8400-e29b-41d4-a716-446655440009', '550e8400-e29b-41d4-a716-446655440002', NULL,
        '750e8400-e29b-41d4-a716-446655440009', NULL, 'Nội dung có hình ảnh không phù hợp', 'DISMISSED',
        '550e8400-e29b-41d4-a716-446655440001', DATE_SUB(NOW(), INTERVAL 3 HOUR), DATE_SUB(NOW(), INTERVAL 12 HOUR),
        NOW()),
       ('d50e8400-e29b-41d4-a716-446655440010', '550e8400-e29b-41d4-a716-446655440003', NULL,
        '750e8400-e29b-41d4-a716-446655440010', NULL, 'Nội dung vi phạm quyền tác giả', 'PENDING', NULL, NULL,
        DATE_SUB(NOW(), INTERVAL 6 HOUR), NOW());




-- ============================================
-- RESET AUTO_INCREMENT AND FOREIGN_KEY_CHECKS
-- ============================================
SET
FOREIGN_KEY_CHECKS = 1;