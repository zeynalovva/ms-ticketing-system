package az.zeynalov.bffweb.api.inventory;


import az.zeynalov.bffweb.api.inventory.request.ConcertRegistrationRequest;
import az.zeynalov.bffweb.api.inventory.response.ConcertListResponse;
import az.zeynalov.bffweb.model.dto.ConcertDto;
import az.zeynalov.commonlib.model.constant.CommonConstants.PageConstants;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ms-inventory", url = "http://localhost:8082/v1/api")
public interface InventoryClient {

  @PostMapping("/private/inventory/concert/register")
  ConcertDto registerConcert(ConcertRegistrationRequest request);

  @GetMapping("/public/inventory/concert/{concertId}")
  ConcertDto getConcertById(@PathVariable String concertId);

  @GetMapping("/public/inventory/concerts")
  ConcertListResponse getConcerts(
      @RequestParam(defaultValue = PageConstants.DEFAULT_PAGE) int page,
      @RequestParam(defaultValue = PageConstants.DEFAULT_PAGE_SIZE) int size);
}
