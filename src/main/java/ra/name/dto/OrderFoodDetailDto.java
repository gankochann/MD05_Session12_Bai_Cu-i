package ra.name.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class OrderFoodDetailDto {
    private long oderId;
    private long foodId;
    private int quantity;
    private double priceBuy;
}
