package az.zeynalov.order.client.inventory.request;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ConcertRegistrationRequest {

  public String name;

  public int totalTickets;
}
