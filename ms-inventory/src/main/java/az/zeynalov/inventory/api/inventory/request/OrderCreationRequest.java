package az.zeynalov.inventory.api.inventory.request;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderCreationRequest {
  private String concertId;
  private int quantity;
}
