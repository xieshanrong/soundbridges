package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.DelQuickCateCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.DelQuickCateCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DelQuickCateCustomizeController {

    @Autowired
    private DelQuickCateCustomizeService delQuickCateCustomizeService;

    @PostMapping("/api/lcplogics/delQuickCate")
    public ApiReturn<Boolean> delQuickCate(@RequestBody DelQuickCateCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(delQuickCateCustomizeService.delQuickCate(body.getCId()));
    } 

}
