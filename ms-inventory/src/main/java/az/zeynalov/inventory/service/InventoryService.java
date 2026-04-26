package az.zeynalov.inventory.service;


import az.zeynalov.inventory.api.inventory.request.ConcertRegistrationRequest;
import az.zeynalov.inventory.api.inventory.response.ConcertListResponse;
import az.zeynalov.inventory.model.dto.ConcertDto;
import az.zeynalov.inventory.model.entity.Concert;
import az.zeynalov.inventory.repository.InventoryRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

  private final InventoryRepository inventoryRepository;
  private final static int MAX_PAGE_SIZE = 50;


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

  public ConcertDto getConcertById(String concertId) {
    Concert concert = inventoryRepository.findById(concertId)
        .orElseThrow(() -> new RuntimeException("Concert not found"));

    return ConcertDto.builder()
        .id(concert.getId())
        .ownerId(concert.getOwnerId())
        .name(concert.getName())
        .availableTickets(concert.getAvailableTickets())
        .build();
  }

  public ConcertListResponse getAllConcerts(int page, int size) {
    size = Math.min(size, MAX_PAGE_SIZE);

    Page<Concert> concertPage = inventoryRepository.findAll(PageRequest.of(page, size));
    List<ConcertDto> concerts = concertPage.stream()
        .map(concert -> ConcertDto.builder()
            .id(concert.getId())
            .ownerId(concert.getOwnerId())
            .name(concert.getName())
            .availableTickets(concert.getAvailableTickets())
            .build())
        .toList();

    return ConcertListResponse.builder()
        .total(concerts.size())
        .currentPage(page)
        .concerts(concerts)
        .build();
  }
}
