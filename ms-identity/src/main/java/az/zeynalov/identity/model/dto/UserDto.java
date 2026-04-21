package az.zeynalov.identity.model.dto;


import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserDto {

  private UUID id;
  private String username;
  private String email;
  private String firstName;
  private String lastName;

}
