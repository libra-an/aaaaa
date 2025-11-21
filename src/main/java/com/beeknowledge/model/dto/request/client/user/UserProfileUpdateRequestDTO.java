package com.beeknowledge.model.dto.request.client.user;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileUpdateRequestDTO {
    @Size(max = 100, message = "Họ tên không được vượt quá 100 ký tự")
    private String fullName;
    @Size(max = 500, message = "Tiểu sử (bio) không được vượt quá 500 ký tự")
    private String bio;
    @Size(max = 500, message = "Đường dẫn ảnh đại diện không được vượt quá 500 ký tự")
    private String profileImageUrl;
    @Size(max = 20, message = "Số điện thoại không được vượt quá 20 ký tự")
    private String phoneNumber;

}
