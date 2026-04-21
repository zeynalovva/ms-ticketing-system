package az.zeynalov.inventory.model.entity;


import jakarta.annotation.PostConstruct;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "concerts")
public class Concert {

  @Id
  private String id;

  @Field(name = "owner_id")
  private String ownerId;

  @Field(name = "name")
  private String name;

  @Field(name = "available_tickets")
  private int availableTickets;

  @PostConstruct
  private void assignId(){
    this.id = UUID.randomUUID().toString();
  }
}
