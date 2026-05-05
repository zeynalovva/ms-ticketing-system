package az.zeynalov.inventory.api.inventory;


import az.zeynalov.inventory.api.inventory.request.OrderCreationRequest;
import az.zeynalov.inventory.model.entity.enums.OrderStatus;
import az.zeynalov.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api/internal/inventory")
@RequiredArgsConstructor
public class InventoryInternalController {

  private final InventoryService inventoryService;

  @PostMapping("/concert/reserve")
  public ResponseEntity<OrderStatus> reserveTickets(@RequestBody OrderCreationRequest request){
    return ResponseEntity.ok(inventoryService.reserveTickets(request));
  }

  @PostMapping("/concert/rollback")
  public ResponseEntity<Void> rollbackTickets(@RequestBody OrderCreationRequest request){
    inventoryService.rollbackTickets(request);
    return ResponseEntity.ok().build();
  }

}
