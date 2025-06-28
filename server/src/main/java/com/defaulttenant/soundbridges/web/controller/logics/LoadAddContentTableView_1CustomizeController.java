package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.service.logics.LoadAddContentTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CFAD846475378B02037B3764B4FB611; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadAddContentTableView_1CustomizeControllerDto; 

@RestController
public class LoadAddContentTableView_1CustomizeController {

    @Autowired
    private LoadAddContentTableView_1CustomizeService loadAddContentTableView_1CustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/dashboard/addContent/0",rules = { })})
    @PostMapping("/api/lcplogics/loadAddContentTableView_1")
    public ApiReturn<AnonymousStructure_6CFAD846475378B02037B3764B4FB611> loadAddContentTableView_1(@RequestBody LoadAddContentTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadAddContentTableView_1CustomizeService.loadAddContentTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
