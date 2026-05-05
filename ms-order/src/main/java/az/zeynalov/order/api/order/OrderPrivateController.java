package az.zeynalov.order.api.order;

import az.zeynalov.commonlib.model.constant.CommonConstants.HttpHeader;
import az.zeynalov.order.api.order.request.OrderCreationRequest;
import az.zeynalov.order.model.dto.OrderDto;
import az.zeynalov.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api/private/order")
@RequiredArgsConstructor
public class OrderPrivateController {

  private final OrderService orderService;

  @PostMapping
  public ResponseEntity<OrderDto> createOrder(
      @RequestHeader(HttpHeader.X_USER_ID) String userId,
      @RequestBody OrderCreationRequest request){
    return ResponseEntity.ok(orderService.createOrder(request, userId));
  }


}
