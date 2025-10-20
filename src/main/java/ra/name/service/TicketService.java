package ra.name.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.name.dto.TicketDto;
import ra.name.model.Ticket;
import ra.name.repository.ITicket;

@Service
public class TicketService {
    @Autowired
    private ITicket iTicket;

    //tim id
    public Ticket findTicketById(long id){
        return iTicket.findById(id).orElse(null);
    }

    //get
    public Page<Ticket> findAllTicket(Pageable pageable){
        return iTicket.findAll(pageable);
    }

    //post
    public Ticket save(TicketDto ticketDto){
        Ticket ticket = Ticket.builder()
                .ticketName(ticketDto.getTicketName())
                .description(ticketDto.getDescription())
                .price(ticketDto.getPrice())
                .build();
        if(ticket != null){
            return  iTicket.save(ticket);
        }else {
            return null;
        }
    }

    //put
    public Ticket update(TicketDto ticketDto, long id){
        Ticket ticket = findTicketById(id);
        if(ticket != null){
            ticket.setId(id);
            ticket.setTicketName(ticketDto.getTicketName());
            ticket.setDescription(ticketDto.getDescription());
            ticket.setPrice(ticketDto.getPrice());
            return iTicket.save(ticket);
        }else {
            return null;
        }
    }

    //deltete
    public String delete(long id){
        Ticket ticket = findTicketById(id);
        if(ticket != null){
            iTicket.delete(ticket);
            return "delete success";
        }else {
            return "delete fail";
        }
    }

}
