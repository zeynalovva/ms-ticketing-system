package az.zeynalov.inventory.service;


import az.zeynalov.inventory.api.inventory.request.ConcertRegistrationRequest;
import az.zeynalov.inventory.model.dto.ConcertDto;
import az.zeynalov.inventory.model.entity.Concert;
import az.zeynalov.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

  private final InventoryRepository inventoryRepository;


  public ConcertDto registerConcert(ConcertRegistrationRequest request) {
    Concert concert = Concert.builder()
        .ownerId(request.getOwnerId())
        .name(request.getName())
        .availableTickets(request.getTotalTickets())
        .build();

    inventoryRepository.save(concert);

    return ConcertDto.builder()
        .id(concert.getId())
        .ownerId(concert.getOwnerId())
        .name(concert.getName())
        .availableTickets(concert.getAvailableTickets())
        .build();
  }
}
