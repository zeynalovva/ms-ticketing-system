package az.zeynalov.bffweb.service;


import az.zeynalov.bffweb.api.inventory.InventoryClient;
import az.zeynalov.bffweb.api.inventory.request.ConcertRegistrationRequest;
import az.zeynalov.bffweb.model.dto.ConcertDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

  private final InventoryClient inventoryClient;

  public ConcertDto registerConcert(ConcertRegistrationRequest request) {
    return inventoryClient.registerConcert(request);
  }

}
