package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.CreateActionRecordCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateActionRecordCustomizeControllerDto; 

@RestController
public class CreateActionRecordCustomizeController {

    @Autowired
    private CreateActionRecordCustomizeService createActionRecordCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/m/index/tabList/personCenter/0",rules = { }),@ValidationRuleGroup(value = "/m/index/cateAll/0",rules = { }),@ValidationRuleGroup(value = "/m/index/textdetail/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/textIndex/1",rules = { }),@ValidationRuleGroup(value = "/m/index/faceToFace/0",rules = { }),@ValidationRuleGroup(value = "/m/index/accountDel/0",rules = { }),@ValidationRuleGroup(value = "/zsjTest/0",rules = { }),@ValidationRuleGroup(value = "/m/index/tabList/textIndex/0",rules = { }),@ValidationRuleGroup(value = "/m/index/videoShow/0",rules = { })})
    @PostMapping("/api/lcplogics/createActionRecord")
    public void createActionRecord(@RequestBody CreateActionRecordCustomizeControllerDto body) throws Exception {
        createActionRecordCustomizeService.createActionRecord(body.getParam());
    } 

}
