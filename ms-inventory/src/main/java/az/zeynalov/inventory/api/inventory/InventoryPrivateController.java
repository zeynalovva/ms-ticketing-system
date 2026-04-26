package az.zeynalov.inventory.api.inventory;

import az.zeynalov.commonlib.model.constant.CommonConstants.HttpHeader;
import az.zeynalov.inventory.api.inventory.request.ConcertRegistrationRequest;
import az.zeynalov.inventory.model.dto.ConcertDto;
import az.zeynalov.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/api/private/inventory")
public class InventoryPrivateController {

  private final InventoryService inventoryService;

  @PostMapping("/concert/register")
  public ResponseEntity<ConcertDto> registerConcert(
      @RequestHeader(HttpHeader.X_USER_ID) String userId,
      @RequestBody ConcertRegistrationRequest request) {
    request.setOwnerId(userId);
    return ResponseEntity.ok(inventoryService.registerConcert(request));
  }



}
