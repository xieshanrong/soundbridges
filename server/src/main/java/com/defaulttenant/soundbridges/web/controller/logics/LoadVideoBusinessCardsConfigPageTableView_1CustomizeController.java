package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadVideoBusinessCardsConfigPageTableView_1CustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7810753B6C04C51A01BBBA7CCB6D68AE; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.service.logics.LoadVideoBusinessCardsConfigPageTableView_1CustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LoadVideoBusinessCardsConfigPageTableView_1CustomizeController {

    @Autowired
    private LoadVideoBusinessCardsConfigPageTableView_1CustomizeService loadVideoBusinessCardsConfigPageTableView_1CustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/dashboard/videoBusinessCardsConfigPage/0",rules = { })})
    @PostMapping("/api/lcplogics/loadVideoBusinessCardsConfigPageTableView_1")
    public ApiReturn<AnonymousStructure_7810753B6C04C51A01BBBA7CCB6D68AE> loadVideoBusinessCardsConfigPageTableView_1(@RequestBody LoadVideoBusinessCardsConfigPageTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadVideoBusinessCardsConfigPageTableView_1CustomizeService.loadVideoBusinessCardsConfigPageTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
