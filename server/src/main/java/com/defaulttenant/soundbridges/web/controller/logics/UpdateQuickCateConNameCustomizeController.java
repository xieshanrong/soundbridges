package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.UpdateQuickCateConNameCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.UpdateQuickCateConNameCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class UpdateQuickCateConNameCustomizeController {

    @Autowired
    private UpdateQuickCateConNameCustomizeService updateQuickCateConNameCustomizeService;

    @PostMapping("/api/lcplogics/updateQuickCateConName")
    public ApiReturn<Long> updateQuickCateConName(@RequestBody UpdateQuickCateConNameCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(updateQuickCateConNameCustomizeService.updateQuickCateConName(body.getContent(), body.getId()));
    } 

}
