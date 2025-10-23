package ra.name.dto;

import lombok.*;

import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TicketDto {
       private long id;
       private String ticketName;
       private String description;
       private double price;
}
