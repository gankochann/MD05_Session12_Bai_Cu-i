package ra.name.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.w3c.dom.stylesheets.LinkStyle;
import ra.name.model.OrderFoodDetail;

import java.util.List;

public interface IOderFoodDetail extends JpaRepository<OrderFoodDetail,Long> {
    List<OrderFoodDetail> findAllByOderId(long id);
}
