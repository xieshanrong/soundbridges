package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CreateQuickCateNameCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateQuickCateNameCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateQuickCateNameCustomizeController {

    @Autowired
    private CreateQuickCateNameCustomizeService createQuickCateNameCustomizeService;

    @PostMapping("/api/lcplogics/createQuickCateName")
    public ApiReturn<Long> createQuickCateName(@RequestBody CreateQuickCateNameCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createQuickCateNameCustomizeService.createQuickCateName(body.getName()));
    } 

}
