package az.zeynalov.identity.service;

import az.zeynalov.commonlib.model.constant.CommonConstants.JwtConstants;
import az.zeynalov.identity.api.auth.request.UserLoginRequest;
import az.zeynalov.identity.exception.UserAlreadyExistsException;
import az.zeynalov.identity.exception.UserDoesntExistException;
import az.zeynalov.identity.exception.entity.ErrorMessage;
import az.zeynalov.identity.model.dto.JwtTokenDto;
import az.zeynalov.identity.model.dto.UserDto;
import az.zeynalov.identity.api.auth.request.UserRegistrationRequest;
import az.zeynalov.identity.model.entity.User;
import az.zeynalov.identity.model.entity.User.UserRole;
import az.zeynalov.identity.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.Date;
import java.util.HexFormat;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final UserRepository userRepository;

  @Value("${application.private-key}")
  private String privateKey;

  public UserDto registerUser(UserRegistrationRequest request) {
    throwIfUserExists(request);

    User user = User.builder()
        .username(request.getUsername())
        .email(request.getEmail())
        .firstName(request.getFirstName())
        .lastName(request.getLastName())
        .password(hashPassword(request.getPassword()))
        .role(UserRole.USER)
        .build();

    userRepository.save(user);

    return UserDto.builder()
        .id(user.getId())
        .username(user.getUsername())
        .email(user.getEmail())
        .firstName(user.getFirstName())
        .lastName(user.getLastName())
        .build();
  }

  public JwtTokenDto login(UserLoginRequest request) {
    User user = userRepository.findByUsername(request.getUsername())
        .orElseThrow(() -> UserDoesntExistException.of(ErrorMessage.USER_DOESNT_EXIST));

    if (!user.getPassword().equals(hashPassword(request.getPassword()))) {
      throw UserDoesntExistException.of(ErrorMessage.INVALID_CREDENTIALS);
    }

    String accessToken = getToken(user, TokenType.ACCESS_TOKEN);
    String refreshToken = getToken(user, TokenType.REFRESH_TOKEN);

    return JwtTokenDto.builder()
        .accessToken(accessToken)
        .refreshToken(refreshToken)
        .build();
  }

  private String getToken(User user, TokenType type) {
    Map<String, Object> claims = Map.of(
        JwtConstants.USED_ID, user.getId().toString(),
        JwtConstants.EMAIL, user.getEmail(),
        JwtConstants.ROLES, user.getRole().name(),
        JwtConstants.FIRST_NAME, user.getFirstName(),
        JwtConstants.LAST_NAME, user.getLastName()
    );

    Date expirationDate = switch (type) {
      case ACCESS_TOKEN -> new Date(System.currentTimeMillis() + 900000); // 15 minutes
      case REFRESH_TOKEN -> new Date(System.currentTimeMillis() + 604800000); // 7 days
    };

    return Jwts.builder()
        .setSubject(user.getUsername())
        .addClaims(claims)
        .setIssuedAt(new Date())
        .setExpiration(expirationDate)
        .signWith(getPrivateKey())
        .compact();
  }

  private PrivateKey getPrivateKey() {
    try {
      final KeyFactory keyFactory = KeyFactory.getInstance("RSA");
      final Base64.Decoder decoder = Base64.getDecoder();
      final PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(decoder
          .decode(privateKey));

      return keyFactory.generatePrivate(privateKeySpec);
    } catch (Exception e) {
      throw new RuntimeException("Error loading private key", e);
    }
  }

  private String hashPassword(String password) {
    try {
      MessageDigest digest = MessageDigest.getInstance("SHA-256");
      byte[] encodedHash = digest.digest(password.getBytes(StandardCharsets.UTF_8));
      return HexFormat.of().formatHex(encodedHash);
    } catch (Exception e) {
      throw new RuntimeException("Error hashing password", e);
    }
  }

  private void throwIfUserExists(UserRegistrationRequest request) {
    if (userRepository.existsByUsernameOrEmail(request.getUsername(), request.getEmail())) {
      throw UserAlreadyExistsException.of(ErrorMessage.USER_ALREADY_EXISTS);
    }
  }

  private enum TokenType {
    ACCESS_TOKEN,
    REFRESH_TOKEN
  }

}
