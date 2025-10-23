package ra.name.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ra.name.model.Food;
import ra.name.model.Ticket;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class OderDtoResp {
    private long id;
    private String salesAgent;
    private double totalAmount;
    List<Food> foods;
    List<Ticket> tickets;
    private LocalDateTime oderDate;
}
