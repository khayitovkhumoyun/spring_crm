package spring_rest_hello_word.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import spring_rest_hello_word.dto.AuthResponse;
import spring_rest_hello_word.dto.LoginRequest;
import spring_rest_hello_word.dto.RegisterRequest;
import spring_rest_hello_word.entity.User;
import spring_rest_hello_word.repository.UserRepository;
import spring_rest_hello_word.security.JwtTokenProvider;

import java.time.LocalDate;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Authentication va Authorization API endpoints")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Operation(summary = "Login", description = "Telefon raqami yoki email va password bilan login qilish")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Muvaffaqiyatli login",
                    content = @Content(schema = @Schema(implementation = AuthResponse.class))),
            @ApiResponse(responseCode = "401", description = "Noto'g'ri credentials")
    })
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            // Telefon yoki email orqali foydalanuvchini topish
            Optional<User> user = userRepository.findByPhoneNumber(loginRequest.getPhoneNumber());
            if (user.isEmpty()) {
                user = userRepository.findByEmail(loginRequest.getPhoneNumber());
            }

            if (user.isEmpty()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Invalid phone number or email");
            }

            String username = user.get().getPhoneNumber();

            // Authentication
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            username,
                            loginRequest.getPassword()
                    )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String token = jwtTokenProvider.generateToken(authentication);

            User userEntity = user.get();
            AuthResponse response = new AuthResponse();
            response.setToken(token);
            response.setUserId(userEntity.getId());
            response.setPhoneNumber(userEntity.getPhoneNumber());
            response.setEmail(userEntity.getEmail());
            response.setIsAdmin(userEntity.getIsAdmin());
            response.setIsTeacher(userEntity.getIsTeacher());
            response.setIsStudent(userEntity.getIsStudent());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid credentials: " + e.getMessage());
        }
    }

    @Operation(summary = "Register", description = "Yangi foydalanuvchi ro'yxatdan o'tkazish")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Muvaffaqiyatli ro'yxatdan o'tdi",
                    content = @Content(schema = @Schema(implementation = AuthResponse.class))),
            @ApiResponse(responseCode = "400", description = "Telefon raqami yoki email allaqachon mavjud")
    })
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest registerRequest) {
        // Telefon raqami tekshiruvi
        if (userRepository.existsByPhoneNumber(registerRequest.getPhoneNumber())) {
            return ResponseEntity.badRequest()
                    .body("Phone number is already in use");
        }

        // Email tekshiruvi (agar berilgan bo'lsa)
        if (registerRequest.getEmail() != null && !registerRequest.getEmail().isEmpty()) {
            if (userRepository.existsByEmail(registerRequest.getEmail())) {
                return ResponseEntity.badRequest()
                        .body("Email is already in use");
            }
        }

        // Yangi foydalanuvchi yaratish
        User user = new User();
        user.setPhoneNumber(registerRequest.getPhoneNumber());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setIsAdmin(registerRequest.getIsAdmin() != null && registerRequest.getIsAdmin());
        user.setIsStaff(registerRequest.getIsStaff() != null && registerRequest.getIsStaff());
        user.setIsStudent(registerRequest.getIsStudent() != null && registerRequest.getIsStudent());
        user.setIsTeacher(registerRequest.getIsTeacher() != null && registerRequest.getIsTeacher());
        user.setIsActive(true);
        user.setEmailVerified(false);
        user.setCreatedAt(LocalDate.now());
        user.setUpdatedAt(LocalDate.now());

        User savedUser = userRepository.save(user);

        // Token generatsiya qilish
        String token = jwtTokenProvider.generateTokenFromUsername(savedUser.getPhoneNumber());

        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setUserId(savedUser.getId());
        response.setPhoneNumber(savedUser.getPhoneNumber());
        response.setEmail(savedUser.getEmail());
        response.setIsAdmin(savedUser.getIsAdmin());
        response.setIsTeacher(savedUser.getIsTeacher());
        response.setIsStudent(savedUser.getIsStudent());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get current user", description = "Joriy autentifikatsiya qilingan foydalanuvchi ma'lumotlarini olish")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Foydalanuvchi ma'lumotlari",
                    content = @Content(schema = @Schema(implementation = User.class))),
            @ApiResponse(responseCode = "401", description = "Authenticated emas")
    })
    @io.swagger.v3.oas.annotations.security.SecurityRequirement(name = "Bearer Authentication")
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Not authenticated");
        }

        String username = authentication.getName();
        Optional<User> user = userRepository.findByPhoneNumber(username);

        if (user.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(user.get());
    }
}

