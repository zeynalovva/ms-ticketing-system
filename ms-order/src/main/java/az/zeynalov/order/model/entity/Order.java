package az.zeynalov.order.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

@Builder
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

  @Id
  @UuidGenerator
  public UUID id;

  private String userId;
  private String concertId;
  private int quantity;
  private OrderStatus orderStatus;

  public enum OrderStatus {
    PENDING,
    CONFIRMED,
    FAILED
  }
}
