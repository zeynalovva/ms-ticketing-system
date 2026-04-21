package az.zeynalov.bffweb.api.inventory;


import az.zeynalov.bffweb.api.inventory.request.ConcertRegistrationRequest;
import az.zeynalov.bffweb.model.dto.ConcertDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "ms-inventory", url = "http://localhost:8082/v1/api/private/inventory/")
public interface InventoryClient {


  @PostMapping("/concert/register")
  ConcertDto registerConcert(ConcertRegistrationRequest request);
}
