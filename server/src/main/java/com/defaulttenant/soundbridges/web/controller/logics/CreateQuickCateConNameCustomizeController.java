package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.CreateQuickCateConNameCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateQuickCateConNameCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateQuickCateConNameCustomizeController {

    @Autowired
    private CreateQuickCateConNameCustomizeService createQuickCateConNameCustomizeService;

    @PostMapping("/api/lcplogics/createQuickCateConName")
    public ApiReturn<Long> createQuickCateConName(@RequestBody CreateQuickCateConNameCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createQuickCateConNameCustomizeService.createQuickCateConName(body.getContent(), body.getCId()));
    } 

}
