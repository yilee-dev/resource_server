package dh.resource.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/users")
    public String getUsers(@AuthenticationPrincipal Jwt jwt) {
        Map<String, Object> claims = jwt.getClaims();
        Object o = claims.get("empNo");
        if (o instanceof String empNo) {
            System.out.println(empNo);
        }
        String preferredUsername = jwt.getClaimAsString("preferred_username");
        return "Hello, " + preferredUsername + " (from Resource Server)";
    }

    @GetMapping("/test")
    public String getTest() {
        return "ok";
    }
}
