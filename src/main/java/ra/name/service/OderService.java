package ra.name.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ra.name.dto.OderDto;
import ra.name.dto.OderDtoResp;
import ra.name.model.*;
import ra.name.repository.IOder;
import ra.name.repository.IOderFoodDetail;
import ra.name.repository.IOderTicketDetail;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class OderService {
    @Autowired
    private IOder iOder;
    @Autowired
    private OderTicketDetailService oderTicketDetailService;
    @Autowired
    private OderFoodDetailService oderFoodDetailService;
    @Autowired
    private TicketService ticketService;
    @Autowired
    private FoodService foodService;
    @Autowired
    private IOderFoodDetail iOderFoodDetail;
    @Autowired
    private IOderTicketDetail iOderTicketDetail;

    //tim ra oder qua id
    public Oder findOderById(long id){
        return iOder.findById(id).orElse(null);
    }

    //lay danh sach oder co phan trang
    public Page<Oder> findAll(Pageable pageable){
        return iOder.findAll(pageable);
    }

    //them 1 oder moi
    public ResponseEntity<?> createOder(OderDto oderDto, Account account){
//        double totalPriceFood = 0;
//        double todalPriceTicket = 0;
//        //tinh tong tien cho food
//        for (Map.Entry<Long , Integer> entry : oderDto.getFoods().entrySet()){
//            Food food = foodService.findFoodById(entry.getKey());
//            totalPriceFood += food.getPrice()* entry.getValue();
//        }
//        //tinh tong tien cho ticket
//        for(Map.Entry<Long, Integer> entry : oderDto.getTickets().entrySet()){
//            Ticket ticket = ticketService.findTicketById(entry.getKey());
//            todalPriceTicket += ticket.getPrice()* entry.getValue();
//        }
//        //tim dc ra oder
//        Oder oder = new Oder();
//        oder.setOderDate(LocalDateTime.now());
//        oder.setSalesAgent(account);
//        oder.setTotalAmount(totalPriceFood + todalPriceTicket);
//        //set cac gia tri cho 2 bang ticket vs food
//        try {
//            Oder newOder = iOder.save(oder);
//            //set thong tin cho food
//            for(Map.Entry<Long , Integer> entry : oderDto.getFoods().entrySet()){
//                Food food = foodService.findFoodById(entry.getKey());
//                OrderFoodDetail orderFoodDetail = new OrderFoodDetail();
//                orderFoodDetail.setFood(food);
//                orderFoodDetail.setOder(newOder);
//                orderFoodDetail.setQuantity(entry.getValue());
//                orderFoodDetail.setPriceBuy(food.getPrice());
//                oderFoodDetailService.saveFood(orderFoodDetail);
//            }
//            //set thong tin cho ticket
//            for (Map.Entry<Long,Integer> entry : oderDto.getTickets().entrySet()){
//                Ticket ticket = ticketService.findTicketById(entry.getKey());
//                OrderTicketDetail orderTicketDetail = new OrderTicketDetail();
//                orderTicketDetail.setOder(newOder);
//                orderTicketDetail.setTicket(ticket);
//                orderTicketDetail.setQuantity(entry.getValue());
//                orderTicketDetail.setPriceBuy(ticket.getPrice());
//                oderTicketDetailService.saveTicket(orderTicketDetail);
//
//            }
//            log.info("tao oder thanh cong");
//            return new ResponseEntity<>(newOder, HttpStatus.OK);
//        }catch (Exception e){
//            log.error("them oder that bai");
//            return ResponseEntity.badRequest().build();
//        }

       try {
           double totalFood = 0;
           double totalTicket = 0;
           Oder oder = new Oder();
           oder.setOderDate(LocalDateTime.now());
           oder.setSalesAgent(account);
           oder = iOder.save(oder);
           for (Map.Entry<Long , Integer> entry : oderDto.getFoods().entrySet()){
               Food food = foodService.findFoodById(entry.getKey());
               totalFood += food.getPrice()* entry.getValue();
               OrderFoodDetail orderFoodDetail = new OrderFoodDetail();
               orderFoodDetail.setOder(oder);
               orderFoodDetail.setFood(food);
               orderFoodDetail.setQuantity(entry.getValue());
               orderFoodDetail.setPriceBuy(food.getPrice());
               iOderFoodDetail.save(orderFoodDetail);
           }
           for (Map.Entry<Long , Integer> entry : oderDto.getTickets().entrySet()){
               Ticket ticket = ticketService.findTicketById(entry.getKey());
               totalTicket += ticket.getPrice()* entry.getValue();
               OrderTicketDetail orderTicketDetail = new OrderTicketDetail();
               orderTicketDetail.setOder(oder);
               orderTicketDetail.setTicket(ticket);
               orderTicketDetail.setQuantity(entry.getValue());
               orderTicketDetail.setPriceBuy(ticket.getPrice());
               iOderTicketDetail.save(orderTicketDetail);
           }
           oder.setTotalAmount(totalFood + totalTicket);
           oder = iOder.save(oder);
           log.info("them oder thanh cong");
           return new ResponseEntity<>(oder, HttpStatus.OK);
       }catch (Exception e){
           log.error("them oder that bai");
           return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
       }
    }

    //lay danh sach chi tiet od
    public ResponseEntity<?> findOderDetailById(long id){
//        Oder oder = findOderById(id);
//        if(oder != null){
//            OderDtoResp oderDtoResp = new OderDtoResp();
//            oderDtoResp.setId(oder.getId());
//            oderDtoResp.setOderDate(oder.getOderDate());
//            oderDtoResp.setSalesAgent(oder.getSalesAgent().getFullName());
//            oderDtoResp.setTotalAmount(oder.getTotalAmount());
//            List<OrderFoodDetail> orderFoodDetails =iOderFoodDetail.findFoodById(id);
//            List<OrderTicketDetail> orderTicketDetails = iOderTicketDetail.findOrderTicketDetailById(id);
//            Map<String,Integer> foods = orderFoodDetails.stream().collect(Collectors.toMap(odf -> String.valueOf(odf.getFood()),OrderFoodDetail :: getQuantity));
//            Map<String, Integer> tickets = orderTicketDetails.stream().collect(Collectors.toMap(odt -> String.valueOf(odt.getTicket()),OrderTicketDetail :: getQuantity));
//            oderDtoResp.setFoods(foods);
//            oderDtoResp.setTickets(tickets);
//            return  new ResponseEntity<>(oderDtoResp, HttpStatus.OK);
//        }else {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
        try {
            Oder oder = iOder.findById(id).orElseThrow(() -> new RuntimeException("oder NOT FOUND"));
            OderDtoResp oderDtoResp = OderDtoResp.builder()
                    .id(oder.getId())
                    .salesAgent(oder.getSalesAgent().getFullName())
                    .totalAmount(oder.getTotalAmount())
                    .oderDate(oder.getOderDate())
                    .foods(iOderFoodDetail.findAllByOderId(oder.getId()).stream().map(e -> e.getFood()).toList())
                    .tickets(iOderTicketDetail.findAllByOderId(oder.getId()).stream().map(e -> e.getTicket()).toList())
                    .build();
            return new ResponseEntity<>(oderDtoResp , HttpStatus.OK);
        }catch (Exception e){
            log.error("lay oder that bai");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
