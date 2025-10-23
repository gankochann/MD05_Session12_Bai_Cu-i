package ra.name.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.name.model.OrderTicketDetail;

import java.util.List;

public interface IOderTicketDetail extends JpaRepository<OrderTicketDetail,Long> {
    List<OrderTicketDetail>  findAllByOderId(long id);
}
