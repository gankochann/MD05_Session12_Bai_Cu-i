package ra.name.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "oderFoodDetails")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class OrderFoodDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "food_id")
    private Food food;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "oder_id")
    private Oder oder;
    private int quantity;
    private double priceBuy;
}
