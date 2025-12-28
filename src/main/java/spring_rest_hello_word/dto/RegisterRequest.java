package spring_rest_hello_word.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    @Email(message = "Email formati noto'g'ri")
    private String email;
    
    @NotBlank(message = "Telefon raqami majburiy")
    @Size(min = 9, max = 20, message = "Telefon raqami 9-20 belgi orasida bo'lishi kerak")
    private String phoneNumber;
    
    @NotBlank(message = "Parol majburiy")
    @Size(min = 6, message = "Parol kamida 6 belgi bo'lishi kerak")
    private String password;
    
    private Boolean isAdmin;
    private Boolean isStaff;
    private Boolean isStudent;
    private Boolean isTeacher;
}

