package ra.name.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.name.model.OrderFoodDetail;

public interface IOderFoodDetail extends JpaRepository<OrderFoodDetail,Long> {
}
