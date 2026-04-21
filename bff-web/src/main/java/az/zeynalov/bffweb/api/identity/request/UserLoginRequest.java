package az.zeynalov.bffweb.api.identity.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Data
@Builder
@ToString
public class UserLoginRequest {
  @NotBlank
  private String username;

  @NotBlank
  private String password;
}
