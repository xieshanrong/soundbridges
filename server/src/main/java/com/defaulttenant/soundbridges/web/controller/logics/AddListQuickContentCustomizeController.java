package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.AddListQuickContentCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AddListQuickContentCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AddListQuickContentCustomizeController {

    @Autowired
    private AddListQuickContentCustomizeService addListQuickContentCustomizeService;

    @PostMapping("/api/lcplogics/addListQuickContent")
    public ApiReturn<String> addListQuickContent(@RequestBody AddListQuickContentCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(addListQuickContentCustomizeService.addListQuickContent(body.getQuickContentList(), body.getGroupparam()));
    } 

}
