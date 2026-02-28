package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CreateCateNameCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateCateNameCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateCateNameCustomizeController {

    @Autowired
    private CreateCateNameCustomizeService createCateNameCustomizeService;

    @PostMapping("/api/lcplogics/createCateName")
    public ApiReturn<Long> createCateName(@RequestBody CreateCateNameCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createCateNameCustomizeService.createCateName(body.getName()));
    } 

}
