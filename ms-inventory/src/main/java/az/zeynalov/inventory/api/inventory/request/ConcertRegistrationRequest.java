package az.zeynalov.inventory.api.inventory.request;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ConcertRegistrationRequest {
  @JsonIgnore
  private String ownerId;

  @NotBlank
  public String name;

  @NotBlank
  public int totalTickets;
}
