package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.DelQuickConCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.DelQuickConCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DelQuickConCustomizeController {

    @Autowired
    private DelQuickConCustomizeService delQuickConCustomizeService;

    @PostMapping("/api/lcplogics/delQuickCon")
    public ApiReturn<Boolean> delQuickCon(@RequestBody DelQuickConCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(delQuickConCustomizeService.delQuickCon(body.getId(), body.getCId()));
    } 

}
