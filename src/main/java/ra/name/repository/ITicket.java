package ra.name.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.name.model.Ticket;

public interface ITicket extends JpaRepository<Ticket,Long> {
}
