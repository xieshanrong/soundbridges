package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9845E89698E0AE3694B6A2AE6E9953CB; 
import com.defaulttenant.soundbridges.service.logics.LoadUserModelTableView_jC_2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadUserModelTableView_jC_2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadUserModelTableView_jC_2CustomizeController {

    @Autowired
    private LoadUserModelTableView_jC_2CustomizeService loadUserModelTableView_jC_2CustomizeService;

    @PostMapping("/api/lcplogics/loadUserModelTableView_jC_2")
    public ApiReturn<AnonymousStructure_9845E89698E0AE3694B6A2AE6E9953CB> loadUserModelTableView_jC_2(@RequestBody LoadUserModelTableView_jC_2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadUserModelTableView_jC_2CustomizeService.loadUserModelTableView_jC_2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
