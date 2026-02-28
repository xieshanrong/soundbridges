package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_67358E82FED7C115B0C4CFF5066267F3; 
import com.defaulttenant.soundbridges.service.logics.LoadAddContentTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadAddContentTableView_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadAddContentTableView_1CustomizeController {

    @Autowired
    private LoadAddContentTableView_1CustomizeService loadAddContentTableView_1CustomizeService;

    @PostMapping("/api/lcplogics/loadAddContentTableView_1")
    public ApiReturn<AnonymousStructure_67358E82FED7C115B0C4CFF5066267F3> loadAddContentTableView_1(@RequestBody LoadAddContentTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadAddContentTableView_1CustomizeService.loadAddContentTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getCategory(), body.getUerId()));
    } 

}
