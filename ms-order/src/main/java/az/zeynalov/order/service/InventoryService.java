package az.zeynalov.order.service;


import az.zeynalov.order.api.order.request.OrderCreationRequest;
import az.zeynalov.order.client.inventory.InventoryClient;
import az.zeynalov.order.model.entity.Order.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

  private final InventoryClient inventoryClient;

  public OrderStatus reserveConcertTickets(OrderCreationRequest request) {
    return inventoryClient.reserveConcertTickets(request);
  }

  public void rollbackTickets(OrderCreationRequest request) {
    inventoryClient.rollbackConcertTickets(request);
  }


}
