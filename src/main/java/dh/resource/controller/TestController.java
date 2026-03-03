package dh.resource.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/users")
    public String getUsers(@AuthenticationPrincipal Jwt jwt) {
        String tokenValue = jwt.getTokenValue();
        System.out.println(tokenValue);
        String preferredUsername = jwt.getClaimAsString("preferred_username");
        return "Hello, " + preferredUsername + " (from Resource Server)";
    }
}
