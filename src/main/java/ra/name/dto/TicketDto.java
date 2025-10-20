package ra.name.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TicketDto {
    private String ticketName;
    private String description;
    private double price;
}
