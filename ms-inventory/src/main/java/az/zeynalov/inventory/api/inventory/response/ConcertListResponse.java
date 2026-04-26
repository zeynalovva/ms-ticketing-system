package az.zeynalov.inventory.api.inventory.response;


import az.zeynalov.inventory.model.dto.ConcertDto;
import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ConcertListResponse {

  private long total;
  private int currentPage;
  private List<ConcertDto> concerts;
}
