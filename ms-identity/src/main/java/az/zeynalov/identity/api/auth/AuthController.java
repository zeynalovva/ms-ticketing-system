package az.zeynalov.identity.api.auth;


import az.zeynalov.identity.api.auth.request.UserLoginRequest;
import az.zeynalov.identity.model.dto.JwtTokenDto;
import az.zeynalov.identity.model.dto.UserDto;
import az.zeynalov.identity.api.auth.request.UserRegistrationRequest;
import az.zeynalov.identity.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api/public/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthService authService;

  @PostMapping("/register")
  public ResponseEntity<UserDto> register(@Valid @RequestBody UserRegistrationRequest request){
    return new ResponseEntity<>(authService.registerUser(request), HttpStatus.CREATED);
  }

  @PostMapping("/login")
  public ResponseEntity<JwtTokenDto> login(@Valid @RequestBody UserLoginRequest request){
    return new ResponseEntity<>(authService.login(request), HttpStatus.OK);
  }

}
