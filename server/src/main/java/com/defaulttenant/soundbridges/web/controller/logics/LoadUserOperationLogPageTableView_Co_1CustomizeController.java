package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D3E69A5D81C195D5F8D3D3C37C903F83; 
import com.defaulttenant.soundbridges.service.logics.LoadUserOperationLogPageTableView_Co_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadUserOperationLogPageTableView_Co_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadUserOperationLogPageTableView_Co_1CustomizeController {

    @Autowired
    private LoadUserOperationLogPageTableView_Co_1CustomizeService loadUserOperationLogPageTableView_Co_1CustomizeService;

    @PostMapping("/api/lcplogics/loadUserOperationLogPageTableView_Co_1")
    public ApiReturn<AnonymousStructure_D3E69A5D81C195D5F8D3D3C37C903F83> loadUserOperationLogPageTableView_Co_1(@RequestBody LoadUserOperationLogPageTableView_Co_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadUserOperationLogPageTableView_Co_1CustomizeService.loadUserOperationLogPageTableView_Co_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getPhoneStr(), body.getStatime(), body.getEndtime()));
    } 

}
