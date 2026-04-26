package az.zeynalov.inventory.repository;

import az.zeynalov.inventory.model.entity.Concert;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository extends MongoRepository<Concert, String> {

}
