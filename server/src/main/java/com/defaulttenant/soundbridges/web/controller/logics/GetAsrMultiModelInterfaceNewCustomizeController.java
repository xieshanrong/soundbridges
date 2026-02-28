package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.ResultParamStructure; 
import com.defaulttenant.soundbridges.service.logics.GetAsrMultiModelInterfaceNewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetAsrMultiModelInterfaceNewCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetAsrMultiModelInterfaceNewCustomizeController {

    @Autowired
    private GetAsrMultiModelInterfaceNewCustomizeService getAsrMultiModelInterfaceNewCustomizeService;

    @PostMapping("/api/lcplogics/getAsrMultiModelInterfaceNew")
    public ApiReturn<ResultParamStructure> getAsrMultiModelInterfaceNew(@RequestBody GetAsrMultiModelInterfaceNewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getAsrMultiModelInterfaceNewCustomizeService.getAsrMultiModelInterfaceNew(body.getAsrParam()));
    } 

}
