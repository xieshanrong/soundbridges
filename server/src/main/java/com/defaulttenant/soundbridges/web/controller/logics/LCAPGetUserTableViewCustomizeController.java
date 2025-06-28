package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0C1B55E3C02BF7727EF75A634EA6CEA5; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetUserTableViewCustomizeControllerDto; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetUserTableViewCustomizeService; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LCAPGetUserTableViewCustomizeController {

    @Autowired
    private LCAPGetUserTableViewCustomizeService lCAPGetUserTableViewCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/permissionCenter/userManagement/0",rules = { })})
    @PostMapping("/api/lcplogics/LCAPGetUserTableView")
    public ApiReturn<AnonymousStructure_0C1B55E3C02BF7727EF75A634EA6CEA5> lCAPGetUserTableView(@RequestBody LCAPGetUserTableViewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetUserTableViewCustomizeService.lCAPGetUserTableView(body.getPage(), body.getSize(), body.getFilter()));
    } 

}
