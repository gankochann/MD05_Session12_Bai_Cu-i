package ra.name.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.name.model.OrderTicketDetail;
import ra.name.repository.IOderTicketDetail;

@Service
public class OderTicketDetailService {
    @Autowired
    private IOderTicketDetail iOderTicketDetail;
    public OrderTicketDetail findOderTicketDetailById(long id){
        return iOderTicketDetail.findById(id).orElse(null);
    }

    public OrderTicketDetail saveTicket(OrderTicketDetail orderTicketDetail){
        return iOderTicketDetail.save(orderTicketDetail);
    }

}
