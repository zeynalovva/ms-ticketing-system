package az.zeynalov.order.service;


import az.zeynalov.order.api.order.request.OrderCreationRequest;
import az.zeynalov.order.model.dto.OrderDto;
import az.zeynalov.order.model.entity.Order;
import az.zeynalov.order.model.entity.Order.OrderStatus;
import az.zeynalov.order.repository.OrderRepository;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

  private final OrderRepository orderRepository;
  private final InventoryService inventoryService;


  public OrderDto createOrder(OrderCreationRequest request, String userId) {
    OrderStatus orderStatus = inventoryService.reserveConcertTickets(request);
    if (orderStatus == OrderStatus.FAILED || orderStatus == null) {
      throw new RuntimeException("Failed to reserve tickets");
    }
    try {
      Order order = Order.builder()
          .userId(userId)
          .concertId(request.getConcertId())
          .quantity(request.getQuantity())
          .orderStatus(orderStatus)
          .build();

      orderRepository.save(order);
      return OrderDto.builder()
          .id(order.getId())
          .userId(order.getUserId())
          .concertId(order.getConcertId())
          .quantity(order.getQuantity())
          .orderStatus(order.getOrderStatus())
          .build();
    } catch (Exception e) {
      inventoryService.rollbackTickets(request);
      throw new RuntimeException("Order creation failed: " + e.getMessage());
    }
  }

}
