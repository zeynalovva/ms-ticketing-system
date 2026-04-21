package az.zeynalov.bffweb.config;

import az.zeynalov.bffweb.model.entity.CustomUserDetails;
import az.zeynalov.commonlib.model.constant.CommonConstants;
import az.zeynalov.commonlib.model.constant.CommonConstants.HttpHeader;
import az.zeynalov.commonlib.model.constant.CommonConstants.JwtConstants;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;


@Configuration
public class FeignInterceptor implements RequestInterceptor {

  @Override
  public void apply(RequestTemplate requestTemplate) {
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();

    if (auth != null && auth.getPrincipal() instanceof CustomUserDetails userDetails) {
      Map<String, Object> claims = userDetails.getClaims();

      requestTemplate.header(HttpHeader.AUTHORIZATION, userDetails.getToken());
      requestTemplate.header(HttpHeader.X_USERNAME, userDetails.getUsername());
      requestTemplate.header(HttpHeader.X_USER_ID, claims.get(JwtConstants.USED_ID).toString());
      requestTemplate.header(HttpHeader.X_USER_ROLE, claims.get(JwtConstants.ROLES).toString());
    }
  }
}
