package ra.name.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class OrderTicketDetailDto {
    private long oderId;
    private long ticketId;
    private int quantity;
    private double priceBuy;
}
