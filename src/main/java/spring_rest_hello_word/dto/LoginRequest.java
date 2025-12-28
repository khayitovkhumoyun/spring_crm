package spring_rest_hello_word.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {
    @NotBlank(message = "Telefon raqami yoki email majburiy")
    private String phoneNumber; // yoki email
    
    @NotBlank(message = "Parol majburiy")
    private String password;
}

