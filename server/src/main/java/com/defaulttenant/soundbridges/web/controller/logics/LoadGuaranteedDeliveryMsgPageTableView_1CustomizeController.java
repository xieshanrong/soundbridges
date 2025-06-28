package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadGuaranteedDeliveryMsgPageTableView_1CustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 
import com.defaulttenant.soundbridges.service.logics.LoadGuaranteedDeliveryMsgPageTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_EC3E0F01B40FB41D94437C7FD05D7CAE; 

@RestController
public class LoadGuaranteedDeliveryMsgPageTableView_1CustomizeController {

    @Autowired
    private LoadGuaranteedDeliveryMsgPageTableView_1CustomizeService loadGuaranteedDeliveryMsgPageTableView_1CustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/dashboard/guaranteedDeliveryMsgPage/0",rules = { })})
    @PostMapping("/api/lcplogics/loadGuaranteedDeliveryMsgPageTableView_1")
    public ApiReturn<AnonymousStructure_EC3E0F01B40FB41D94437C7FD05D7CAE> loadGuaranteedDeliveryMsgPageTableView_1(@RequestBody LoadGuaranteedDeliveryMsgPageTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadGuaranteedDeliveryMsgPageTableView_1CustomizeService.loadGuaranteedDeliveryMsgPageTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
