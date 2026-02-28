package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B7816611A8AF5D0782FE0033934876F2; 
import com.defaulttenant.soundbridges.service.logics.LoadUserModelTableView_jC_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadUserModelTableView_jC_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadUserModelTableView_jC_1CustomizeController {

    @Autowired
    private LoadUserModelTableView_jC_1CustomizeService loadUserModelTableView_jC_1CustomizeService;

    @PostMapping("/api/lcplogics/loadUserModelTableView_jC_1")
    public ApiReturn<AnonymousStructure_B7816611A8AF5D0782FE0033934876F2> loadUserModelTableView_jC_1(@RequestBody LoadUserModelTableView_jC_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadUserModelTableView_jC_1CustomizeService.loadUserModelTableView_jC_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getModelId()));
    } 

}
