package az.zeynalov.bffweb.service;


import az.zeynalov.bffweb.api.identity.IdentityClient;
import az.zeynalov.bffweb.api.identity.request.UserLoginRequest;
import az.zeynalov.bffweb.api.identity.request.UserRegistrationRequest;
import az.zeynalov.bffweb.model.dto.ConcertDto;
import az.zeynalov.bffweb.model.dto.JwtTokenDto;
import az.zeynalov.bffweb.model.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final IdentityClient identityClient;

  public UserDto registerUser(UserRegistrationRequest request) {
    return identityClient.register(request);
  }

  public JwtTokenDto login(UserLoginRequest request){
    return identityClient.login(request);
  }


}
