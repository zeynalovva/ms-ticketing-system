package az.zeynalov.bffweb.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletRequest;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

  @Value("${application.public-key}")
  private String PUBLIC_KEY;

  public Claims parseToken(String token) {
    return Jwts.parserBuilder()
        .setSigningKey(getPublicKey())
        .build()
        .parseClaimsJws(token)
        .getBody();
  }


  private String getRawJwtFromHeader(String header) {
    if (header != null && header.startsWith("Bearer ")) {
      return header.substring(7);
    }
    return null;
  }

  public String extractHeader(HttpServletRequest request) {
    String authHeader = request.getHeader("Authorization");
    return getRawJwtFromHeader(authHeader);
  }




  private PublicKey getPublicKey() {
    try {
      byte[] keyBytes = Base64.getDecoder().decode(PUBLIC_KEY);
      X509EncodedKeySpec spec = new X509EncodedKeySpec(keyBytes);
      KeyFactory kf = KeyFactory.getInstance("RSA");
      return kf.generatePublic(spec);
    } catch (Exception e) {
      throw new RuntimeException("Failed to load public key", e);
    }
  }

}
