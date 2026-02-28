package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AD350F2775EB1B70176965CAF777C6B1; 
import com.defaulttenant.soundbridges.service.logics.LoadSessionContentManageTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadSessionContentManageTableView_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadSessionContentManageTableView_1CustomizeController {

    @Autowired
    private LoadSessionContentManageTableView_1CustomizeService loadSessionContentManageTableView_1CustomizeService;

    @PostMapping("/api/lcplogics/loadSessionContentManageTableView_1")
    public ApiReturn<AnonymousStructure_AD350F2775EB1B70176965CAF777C6B1> loadSessionContentManageTableView_1(@RequestBody LoadSessionContentManageTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadSessionContentManageTableView_1CustomizeService.loadSessionContentManageTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
