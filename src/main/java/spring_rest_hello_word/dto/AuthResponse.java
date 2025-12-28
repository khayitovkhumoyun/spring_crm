package spring_rest_hello_word.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String type = "Bearer";
    private Integer userId;
    private String phoneNumber;
    private String email;
    private Boolean isAdmin;
    private Boolean isTeacher;
    private Boolean isStudent;
}

