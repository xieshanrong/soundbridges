package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetCateContentCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.service.logics.GetCateContentCustomizeService; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class GetCateContentCustomizeController {

    @Autowired
    private GetCateContentCustomizeService getCateContentCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/videoShow/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/textIndex/0",rules = { }),@ValidationRuleGroup(value = "/m/index/textdetail/0",rules = { })})
    @PostMapping("/api/lcplogics/getCateContent")
    public ApiReturn<List<MaterialDetailEntity>> getCateContent(@RequestBody GetCateContentCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getCateContentCustomizeService.getCateContent(body.getId()));
    } 

}
