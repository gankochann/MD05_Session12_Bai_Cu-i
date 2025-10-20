package ra.name.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.name.model.Food;

public interface IFood extends JpaRepository<Food,Long> {
}
