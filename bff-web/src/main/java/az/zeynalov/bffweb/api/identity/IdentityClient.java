package az.zeynalov.bffweb.api.identity;

import az.zeynalov.bffweb.api.identity.request.UserLoginRequest;
import az.zeynalov.bffweb.api.identity.request.UserRegistrationRequest;
import az.zeynalov.bffweb.model.dto.JwtTokenDto;
import az.zeynalov.bffweb.model.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ms-identity", url = "http://localhost:8083/v1/api/public/auth/")
public interface IdentityClient {

  @PostMapping("/register")
  UserDto register(@RequestBody UserRegistrationRequest request);

  @PostMapping("/login")
  JwtTokenDto login(@RequestBody UserLoginRequest request);
}
