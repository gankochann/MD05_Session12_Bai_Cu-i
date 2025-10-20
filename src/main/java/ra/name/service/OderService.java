package ra.name.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.name.model.Oder;
import ra.name.repository.IOder;

@Service
public class OderService {
    @Autowired
    private IOder iOder;

    public Oder findOderById(long id){
        return iOder.findById(id).orElse(null);
    }
}
