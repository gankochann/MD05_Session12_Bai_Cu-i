package ra.name.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.name.dto.TicketDto;
import ra.name.model.Ticket;
import ra.name.service.TicketService;

@RestController
@Slf4j
public class TicketController {
    @Autowired
    private TicketService ticketService;

    @GetMapping("/api/v1/tickets")
    public ResponseEntity<Page<Ticket>> findAllTickets(@RequestParam(name = "page",defaultValue = "0")int page,
                                                       @RequestParam(name = "size",defaultValue = "3")int size){
        Pageable pageable =PageRequest.of(page, size);
        log.info("lay danh sach thanh cong");
        return new ResponseEntity<>(ticketService.findAllTicket(pageable), HttpStatus.OK);
    }

    @PostMapping("/api/v1/tickets/add")
    public ResponseEntity<Ticket> addTicket(@RequestBody TicketDto ticketDto){
        log.info("them ticket thanh cong!");
        return new ResponseEntity<>(ticketService.save(ticketDto),HttpStatus.CREATED);
    }

    @PutMapping("/api/v1/tickets/edit/{id}")
    public ResponseEntity<Ticket> updateTicket(@RequestBody TicketDto ticketDto,@PathVariable long id){
        log.info("update ma id ' " + id + " ' thanh cong !");
        return new ResponseEntity<>(ticketService.update(ticketDto,id),HttpStatus.OK);
    }

    @DeleteMapping("/api/v1/tickets/delete/{id}")
    public ResponseEntity<?> deleteTicket(@PathVariable long id){
        log.info("delete ma id ' " + id + " ' thanh cong !");
        return new ResponseEntity<>(ticketService.delete(id) , HttpStatus.OK);
    }

}
