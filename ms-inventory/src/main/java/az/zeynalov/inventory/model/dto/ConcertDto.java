package az.zeynalov.inventory.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ConcertDto {
  private String id;
  private String ownerId;
  private String name;
  private int availableTickets;
}
