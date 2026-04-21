package az.zeynalov.bffweb.security;


import az.zeynalov.bffweb.model.entity.CustomUserDetails;
import az.zeynalov.commonlib.model.constant.CommonConstants.JwtConstants;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

  private final JwtService jwtService;

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
      FilterChain filterChain) throws ServletException, IOException {

    String token = jwtService.extractHeader(request);
    try {
      Claims claims = jwtService.parseToken(token);

      String role = claims.get(JwtConstants.ROLES, String.class);

      CustomUserDetails userDetails = new CustomUserDetails(
          claims.getSubject(),
          token,
          Collections.singleton(new SimpleGrantedAuthority(role)),
          claims
      );

      UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
          userDetails, token, userDetails.getAuthorities());
      SecurityContextHolder.getContext().setAuthentication(auth);

      System.out.println(SecurityContextHolder.getContext().getAuthentication());
    } catch (Exception e) {
      SecurityContextHolder.clearContext();
    }

    filterChain.doFilter(request, response);
  }
}
