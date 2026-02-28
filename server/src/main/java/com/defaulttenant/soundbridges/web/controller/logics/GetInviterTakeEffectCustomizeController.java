package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetInviterTakeEffectCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetInviterTakeEffectCustomizeControllerDto; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetInviterTakeEffectCustomizeController {

    @Autowired
    private GetInviterTakeEffectCustomizeService getInviterTakeEffectCustomizeService;

    @PostMapping("/api/lcplogics/getInviterTakeEffect")
    public ApiReturn<Map<String, String>> getInviterTakeEffect(@RequestBody GetInviterTakeEffectCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getInviterTakeEffectCustomizeService.getInviterTakeEffect(body.getUserId()));
    } 

}
