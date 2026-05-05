package az.zeynalov.order.client.inventory;

import az.zeynalov.order.api.order.request.OrderCreationRequest;
import az.zeynalov.order.model.entity.Order.OrderStatus;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "ms-inventory", url = "http://localhost:8082/v1/api")
public interface InventoryClient {

  @PostMapping("/internal/inventory/concert/reserve")
  OrderStatus reserveConcertTickets(OrderCreationRequest request);

  @PostMapping("/internal/inventory/concert/rollback")
  void rollbackConcertTickets(OrderCreationRequest request);

}