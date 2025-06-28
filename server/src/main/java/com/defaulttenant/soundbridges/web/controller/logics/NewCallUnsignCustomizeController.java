package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.NewCallUnsignCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfNewCallUnsignStructure; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.NewCallUnsignCustomizeControllerDto; 

@RestController
public class NewCallUnsignCustomizeController {

    @Autowired
    private NewCallUnsignCustomizeService newCallUnsignCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/dashboard/orderOrUnsubscribePage/0",rules = { })})
    @PostMapping("/api/lcplogics/newCallUnsign")
    public ApiReturn<ApiReturnOfNewCallUnsignStructure> newCallUnsign(@RequestBody NewCallUnsignCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(newCallUnsignCustomizeService.newCallUnsign(body.getPh()));
    } 

}
