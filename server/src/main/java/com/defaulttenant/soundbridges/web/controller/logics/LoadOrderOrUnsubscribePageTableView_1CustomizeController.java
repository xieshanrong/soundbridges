package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C4C39779D08F48CD93299D7261C72327; 
import com.defaulttenant.soundbridges.service.logics.LoadOrderOrUnsubscribePageTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadOrderOrUnsubscribePageTableView_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadOrderOrUnsubscribePageTableView_1CustomizeController {

    @Autowired
    private LoadOrderOrUnsubscribePageTableView_1CustomizeService loadOrderOrUnsubscribePageTableView_1CustomizeService;

    @PostMapping("/api/lcplogics/loadOrderOrUnsubscribePageTableView_1")
    public ApiReturn<AnonymousStructure_C4C39779D08F48CD93299D7261C72327> loadOrderOrUnsubscribePageTableView_1(@RequestBody LoadOrderOrUnsubscribePageTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadOrderOrUnsubscribePageTableView_1CustomizeService.loadOrderOrUnsubscribePageTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
