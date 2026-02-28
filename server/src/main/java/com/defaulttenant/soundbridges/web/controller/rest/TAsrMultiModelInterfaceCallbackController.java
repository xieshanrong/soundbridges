package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.AsrParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.CallBcakResultStructure; 
import com.defaulttenant.soundbridges.service.logics.GetAsrMultiModelInterfaceCallbackCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestParam; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class TAsrMultiModelInterfaceCallbackController {

    @Autowired
    private GetAsrMultiModelInterfaceCallbackCustomizeService getAsrMultiModelInterfaceCallbackCustomizeService;

    @PostMapping("/rest/tAsrMultiModelInterfaceCallback")
    public CallBcakResultStructure tAsrMultiModelInterfaceCallback(@RequestBody AsrParamStructure request, @RequestParam(required = true) String userId) throws Exception {
        return getAsrMultiModelInterfaceCallbackCustomizeService.getAsrMultiModelInterfaceCallback(request, userId);
    } 

}
