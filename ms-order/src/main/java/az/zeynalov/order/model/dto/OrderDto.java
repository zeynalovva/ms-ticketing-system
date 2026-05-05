package az.zeynalov.order.model.dto;


import az.zeynalov.order.model.entity.Order.OrderStatus;
import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class OrderDto {
  private UUID id;
  private String userId;
  private String concertId;
  private int quantity;
  private OrderStatus orderStatus;
}
