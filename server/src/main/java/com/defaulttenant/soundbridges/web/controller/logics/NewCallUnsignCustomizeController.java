package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfNewCallUnsignStructure; 
import com.defaulttenant.soundbridges.service.logics.NewCallUnsignCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.NewCallUnsignCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class NewCallUnsignCustomizeController {

    @Autowired
    private NewCallUnsignCustomizeService newCallUnsignCustomizeService;

    @PostMapping("/api/lcplogics/newCallUnsign")
    public ApiReturn<ApiReturnOfNewCallUnsignStructure> newCallUnsign(@RequestBody NewCallUnsignCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(newCallUnsignCustomizeService.newCallUnsign(body.getPh()));
    } 

}
