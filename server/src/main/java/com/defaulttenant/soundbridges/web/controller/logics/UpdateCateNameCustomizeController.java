package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.UpdateCateNameCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.UpdateCateNameCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class UpdateCateNameCustomizeController {

    @Autowired
    private UpdateCateNameCustomizeService updateCateNameCustomizeService;

    @PostMapping("/api/lcplogics/updateCateName")
    public ApiReturn<String> updateCateName(@RequestBody UpdateCateNameCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(updateCateNameCustomizeService.updateCateName(body.getName(), body.getId()));
    } 

}
