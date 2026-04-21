package az.zeynalov.bffweb.model.entity;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Getter
@Setter
public class CustomUserDetails implements UserDetails {

  private final String username;
  private final String token;
  private final Collection<? extends GrantedAuthority> authorities;
  private final Map<String, Object> claims;

  public CustomUserDetails(String username, String token,
      Collection<? extends GrantedAuthority> authorities, Map<String, Object> claims) {
    this.username = username;
    this.token = token;
    this.authorities = authorities;
    this.claims = claims;
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return authorities;
  }

  @Override
  public String getPassword() {
    return "";
  }

  @Override
  public String getUsername() {
    return username;
  }

  @Override
  public boolean isAccountNonExpired() {
    return UserDetails.super.isAccountNonExpired();
  }

  @Override
  public boolean isAccountNonLocked() {
    return UserDetails.super.isAccountNonLocked();
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return UserDetails.super.isCredentialsNonExpired();
  }

  @Override
  public boolean isEnabled() {
    return UserDetails.super.isEnabled();
  }
}
