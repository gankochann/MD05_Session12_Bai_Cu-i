package ra.name.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.name.dto.FoodDto;
import ra.name.model.Food;
import ra.name.repository.IFood;

@Service
public class FoodService {
    @Autowired
    private IFood iFood;

    //tim id
    public Food findFoodById(long id){
        return iFood.findById(id).orElse(null);
    }

    //get
    public Page<Food> getAll(Pageable pageable){
        return iFood.findAll(pageable);
    }

    //add
    public Food save(FoodDto foodDto){
        Food food = Food.builder()
                .foodName(foodDto.getFoodName())
                .price(foodDto.getPrice())
                .description(foodDto.getDescription())
                .build();
        if(food != null){
            return iFood.save(food);
        }else {
            return null;
        }
    }

    //update

    public Food update(FoodDto foodDto, long id){
        Food food = findFoodById(id);
        if(food != null){
            food.setId(id);
            food.setFoodName(foodDto.getFoodName());
            food.setPrice(foodDto.getPrice());
            food.setDescription(foodDto.getDescription());
            return iFood.save(food);
        }
        else {
            return null;
        }
    }

    //delete

    public String delete(long id){
        Food food = findFoodById(id);
        if(food != null){
            iFood.delete(food);
            return "delete successfully";
        }else {
            return "delete failed";
        }
    }
}
