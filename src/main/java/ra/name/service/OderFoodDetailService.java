package ra.name.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.name.model.OrderFoodDetail;
import ra.name.repository.IOderFoodDetail;

import java.util.List;

@Service
public class OderFoodDetailService{
    @Autowired
    private IOderFoodDetail iOderFoodDetail;
    public OrderFoodDetail findFoodById(long id){
        return iOderFoodDetail.findById(id).orElse(null);
    }

    public OrderFoodDetail saveFood(OrderFoodDetail orderFoodDetail){
        return iOderFoodDetail.save(orderFoodDetail);
    }
}
