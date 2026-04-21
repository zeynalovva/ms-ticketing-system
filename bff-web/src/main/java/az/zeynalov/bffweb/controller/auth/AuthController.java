package az.zeynalov.bffweb.controller.auth;

import az.zeynalov.bffweb.api.identity.request.UserLoginRequest;
import az.zeynalov.bffweb.api.identity.request.UserRegistrationRequest;
import az.zeynalov.bffweb.model.dto.JwtTokenDto;
import az.zeynalov.bffweb.model.dto.UserDto;
import az.zeynalov.bffweb.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/public/bff-web/auth")
@RequiredArgsConstructor
public class AuthController {
  private final AuthService authService;

  @PostMapping("/register")
  public ResponseEntity<UserDto> register(@Valid @RequestBody UserRegistrationRequest request){
    return ResponseEntity.ok(authService.registerUser(request));
  }

  @PostMapping("/login")
  public ResponseEntity<JwtTokenDto> login(@Valid @RequestBody UserLoginRequest request){
    return ResponseEntity.ok(authService.login(request));
  }
}
