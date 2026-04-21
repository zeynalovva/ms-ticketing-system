package az.zeynalov.bffweb.api.inventory.request;


import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ConcertRegistrationRequest {

  public String name;

  public int totalTickets;
}
