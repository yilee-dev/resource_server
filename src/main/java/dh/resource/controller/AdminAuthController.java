package dh.resource.controller;


import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/auth")
public class AdminAuthController {
    private final RedisTemplate<String, String> redisTemplate;

    private static final String AUTH_MAP = "AUTH_MAP";

    private static final String TOPIC = "auth-refresh-channel";

    @PostMapping("/update")
    public String updatePermission(@RequestBody AuthRequest request) {
        String field = request.getMethod() + ":" + request.getPath();
        redisTemplate.opsForHash().put(AUTH_MAP, field, request.getRole());
        redisTemplate.convertAndSend(TOPIC, "REFRESH_AUTH");
        return "Success: " + field + " -> " + request.getRole();
    }

    @Data
    static class AuthRequest {
        private String method;
        private String path;
        private String role;
    }
}
