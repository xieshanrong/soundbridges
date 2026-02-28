package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_539C401DA2BBC740D479C29D8290495E; 
import com.defaulttenant.soundbridges.service.logics.LoadGuaranteedDeliveryMsgPageTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadGuaranteedDeliveryMsgPageTableView_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadGuaranteedDeliveryMsgPageTableView_1CustomizeController {

    @Autowired
    private LoadGuaranteedDeliveryMsgPageTableView_1CustomizeService loadGuaranteedDeliveryMsgPageTableView_1CustomizeService;

    @PostMapping("/api/lcplogics/loadGuaranteedDeliveryMsgPageTableView_1")
    public ApiReturn<AnonymousStructure_539C401DA2BBC740D479C29D8290495E> loadGuaranteedDeliveryMsgPageTableView_1(@RequestBody LoadGuaranteedDeliveryMsgPageTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadGuaranteedDeliveryMsgPageTableView_1CustomizeService.loadGuaranteedDeliveryMsgPageTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
