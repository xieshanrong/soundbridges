package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetExpireTimeByUseridCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.service.logics.GetExpireTimeByUseridCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetExpireTimeByUseridCustomizeController {

    @Autowired
    private GetExpireTimeByUseridCustomizeService getExpireTimeByUseridCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/textdetail/1",rules = { }),@ValidationRuleGroup(value = "/m/index/textdetail/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/textIndex/1",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/textIndex/0",rules = { })})
    @PostMapping("/api/lcplogics/getExpireTimeByUserid")
    public ApiReturn<Boolean> getExpireTimeByUserid(@RequestBody GetExpireTimeByUseridCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getExpireTimeByUseridCustomizeService.getExpireTimeByUserid(body.getUserId()));
    } 

}
