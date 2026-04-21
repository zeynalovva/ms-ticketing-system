package az.zeynalov.identity.api.auth.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserRegistrationRequest {
  @NotBlank
  @Size(min = 5, max = 50)
  private String username;

  @Email
  @NotBlank
  private String email;

  @NotBlank
  @Size(min = 8, max = 30)
  private String firstName;

  @NotBlank
  @Size(min = 8, max = 30)
  private String lastName;

  @NotBlank
  @Size(min = 8, max = 20, message = "Password must be between 8 and 20 characters")
  private String password;

}
