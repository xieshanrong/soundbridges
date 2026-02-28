package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_68CAEE8385EC930A8766802A83849DCC; 
import com.defaulttenant.soundbridges.service.logics.LoadQuickContentTableView_Co_2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadQuickContentTableView_Co_2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadQuickContentTableView_Co_2CustomizeController {

    @Autowired
    private LoadQuickContentTableView_Co_2CustomizeService loadQuickContentTableView_Co_2CustomizeService;

    @PostMapping("/api/lcplogics/loadQuickContentTableView_Co_2")
    public ApiReturn<AnonymousStructure_68CAEE8385EC930A8766802A83849DCC> loadQuickContentTableView_Co_2(@RequestBody LoadQuickContentTableView_Co_2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadQuickContentTableView_Co_2CustomizeService.loadQuickContentTableView_Co_2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
