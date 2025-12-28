package spring_rest_hello_word.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring_rest_hello_word.repository.UserRepository;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> status = new HashMap<>();
        try {
            // Database connection test
            long userCount = userRepository.count();
            status.put("status", "UP");
            status.put("database", "Connected");
            status.put("usersCount", userCount);
            status.put("message", "Database is working correctly");
        } catch (Exception e) {
            status.put("status", "DOWN");
            status.put("database", "Disconnected");
            status.put("error", e.getMessage());
        }
        return ResponseEntity.ok(status);
    }
}

