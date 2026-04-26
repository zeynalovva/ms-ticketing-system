package az.zeynalov.inventory.api.inventory;


import az.zeynalov.commonlib.model.constant.CommonConstants.PageConstants;
import az.zeynalov.inventory.api.inventory.response.ConcertListResponse;
import az.zeynalov.inventory.model.dto.ConcertDto;
import az.zeynalov.inventory.service.InventoryService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api/public/inventory")
@RequiredArgsConstructor
public class InventoryPublicController {

  private final InventoryService inventoryService;

  @GetMapping("/concert/{concertId}")
  public ResponseEntity<ConcertDto> getConcertById(@PathVariable String concertId) {
    return ResponseEntity.ok(inventoryService.getConcertById(concertId));
  }

  @GetMapping("/concerts")
  public ResponseEntity<ConcertListResponse> getConcerts(
      @RequestParam(defaultValue = PageConstants.DEFAULT_PAGE) int page,
      @RequestParam(defaultValue = PageConstants.DEFAULT_PAGE_SIZE) int size
  ) {
    return ResponseEntity.ok(inventoryService.getAllConcerts(page, size));
  }

}
