package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.AddBurialPointInformationCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.AddBurialPointInformationCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class AddBurialPointInformationCustomizeController {

    @Autowired
    private AddBurialPointInformationCustomizeService addBurialPointInformationCustomizeService;

    @PostMapping("/api/lcplogics/addBurialPointInformation")
    public ApiReturn<String> addBurialPointInformation(@RequestBody AddBurialPointInformationCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(addBurialPointInformationCustomizeService.addBurialPointInformation(body.getBurialPointInforParm()));
    } 

}
