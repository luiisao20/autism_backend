package com.example.demo.users.controller;

import com.example.demo.security.AuthenticatedUser;
import com.example.demo.users.dto.AuthUserResponse;
import com.example.demo.users.dto.LoginRequest;
import com.example.demo.users.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

  private final UserService userService;

  @Value("${app.jwt.cookie-name:AUTH_TOKEN}")
  private String cookieName;

  @Value("${app.jwt.cookie-secure:false}")
  private boolean cookieSecure;

  @PostMapping("/login")
  public ResponseEntity<AuthUserResponse> login(@Valid @RequestBody LoginRequest request) {
    UserService.AuthSessionResult result = userService.login(request);

    // Cookie de sesión HttpOnly (sin Max-Age: expira al cerrar el navegador)
    ResponseCookie sessionCookie = ResponseCookie.from(cookieName, result.token())
        .httpOnly(true)
        .secure(cookieSecure)
        .path("/")
        .sameSite("Lax")
        .build();

    return ResponseEntity.ok()
        .header(HttpHeaders.SET_COOKIE, sessionCookie.toString())
        .body(result.user());
  }

  @PostMapping("/logout")
  public ResponseEntity<Void> logout() {
    ResponseCookie clearCookie = ResponseCookie.from(cookieName, "")
        .httpOnly(true)
        .secure(cookieSecure)
        .path("/")
        .sameSite("Lax")
        .maxAge(0)
        .build();

    return ResponseEntity.noContent()
        .header(HttpHeaders.SET_COOKIE, clearCookie.toString())
        .build();
  }

  @GetMapping("/me")
  public AuthUserResponse me(@AuthenticationPrincipal AuthenticatedUser currentUser) {
    return userService.getPublicProfile(currentUser.getUuid());
  }
}
