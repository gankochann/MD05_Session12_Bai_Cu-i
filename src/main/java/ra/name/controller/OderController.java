package ra.name.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ra.name.dto.OderDto;
import ra.name.security.principal.MyAccountDetail;
import ra.name.service.OderService;

@RestController
@RequestMapping("/api/v1/oders")
public class OderController {
    @Autowired
    private OderService oderService;

    //lay danh sach
    @GetMapping
    public ResponseEntity<?> findAll(@PageableDefault(size = 5,page = 0)Pageable pageable){
        return  new ResponseEntity<>(oderService.findAll(pageable), HttpStatus.OK);
    }

    //them oder
    @PostMapping
    public ResponseEntity<?> saveOder(@RequestBody OderDto oderDto, @AuthenticationPrincipal MyAccountDetail myAccountDetail){
        return oderService.createOder(oderDto,myAccountDetail.getAccount());
    }

    //lay danh sach
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable long id){
        return oderService.findOderDetailById(id);
    }
}
