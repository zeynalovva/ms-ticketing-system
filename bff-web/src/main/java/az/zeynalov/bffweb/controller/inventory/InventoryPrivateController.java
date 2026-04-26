package az.zeynalov.bffweb.controller.inventory;


import az.zeynalov.bffweb.api.inventory.request.ConcertRegistrationRequest;
import az.zeynalov.bffweb.model.dto.ConcertDto;
import az.zeynalov.bffweb.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/private/bff-web/inventory")
@RequiredArgsConstructor
public class InventoryPrivateController {

  private final InventoryService inventoryService;

  @PostMapping("/concert/register")
  @PreAuthorize("hasAnyAuthority('ADMIN')")
  public ResponseEntity<ConcertDto> registerConcert(@RequestBody ConcertRegistrationRequest request){
    return ResponseEntity.ok(inventoryService.registerConcert(request));
  }

}
