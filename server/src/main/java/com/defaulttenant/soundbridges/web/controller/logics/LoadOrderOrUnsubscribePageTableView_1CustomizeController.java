package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.service.logics.LoadOrderOrUnsubscribePageTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_62850D0C9665C27EE080B4D12EFA7FE0; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadOrderOrUnsubscribePageTableView_1CustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LoadOrderOrUnsubscribePageTableView_1CustomizeController {

    @Autowired
    private LoadOrderOrUnsubscribePageTableView_1CustomizeService loadOrderOrUnsubscribePageTableView_1CustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/dashboard/orderOrUnsubscribePage/0",rules = { })})
    @PostMapping("/api/lcplogics/loadOrderOrUnsubscribePageTableView_1")
    public ApiReturn<AnonymousStructure_62850D0C9665C27EE080B4D12EFA7FE0> loadOrderOrUnsubscribePageTableView_1(@RequestBody LoadOrderOrUnsubscribePageTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadOrderOrUnsubscribePageTableView_1CustomizeService.loadOrderOrUnsubscribePageTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
