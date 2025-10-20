package ra.name.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.name.model.OrderFoodDetail;
import ra.name.repository.IOderFoodDetail;

@Service
public class OderFoodDetailService {
    @Autowired
    private IOderFoodDetail iOderFoodDetail;
    public OrderFoodDetail findOderFoodDetailById(long id){
        return iOderFoodDetail.findById(id).orElse(null);
    }

}
