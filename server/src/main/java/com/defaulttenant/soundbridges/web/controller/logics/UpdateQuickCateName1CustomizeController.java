package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.UpdateQuickCateName1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.UpdateQuickCateName1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class UpdateQuickCateName1CustomizeController {

    @Autowired
    private UpdateQuickCateName1CustomizeService updateQuickCateName1CustomizeService;

    @PostMapping("/api/lcplogics/updateQuickCateName1")
    public ApiReturn<Long> updateQuickCateName1(@RequestBody UpdateQuickCateName1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(updateQuickCateName1CustomizeService.updateQuickCateName1(body.getName(), body.getId()));
    } 

}
