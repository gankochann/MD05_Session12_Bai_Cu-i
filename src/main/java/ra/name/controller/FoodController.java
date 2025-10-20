package ra.name.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.name.dto.FoodDto;
import ra.name.model.Food;
import ra.name.service.FoodService;

@RestController
@Slf4j
public class FoodController {
    @Autowired
    private FoodService foodService;

    @GetMapping("/api/v1/foods")
    public ResponseEntity<Page<Food>> getAllFoods(@RequestParam(name = "page" , defaultValue = "0")int page,
                                                  @RequestParam(name = "size" , defaultValue = "3")int size){
        log.info("lay dnah sach thanh cong");
        log.error("lay danh sach that bai");
        return new ResponseEntity<>(foodService.getAll(PageRequest.of(page, size)), HttpStatus.OK);
    }

    @PostMapping("/api/v1/foods/add")
    public ResponseEntity<Food> add(@RequestBody FoodDto foodDto){
        log.info("them thanh cong" );
        return new ResponseEntity<>(foodService.save(foodDto),HttpStatus.CREATED);
    }

    @PutMapping("/api/v1/foods/update/{id}")
    public ResponseEntity<Food> update(@RequestBody FoodDto foodDto , @PathVariable long id){
        log.info("update thanh cong");
        return new ResponseEntity<>(foodService.update(foodDto,id), HttpStatus.OK);
    }

    @DeleteMapping("/api/v1/foods/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable long id){
        log.info("delete thanh cong");
        return new ResponseEntity<>(foodService.delete(id), HttpStatus.OK);
    }
}
