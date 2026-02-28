package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7DF0AA99FAABD036E45CABE710288698; 
import com.defaulttenant.soundbridges.service.logics.LoadWhiteListManagementTableViewCo3CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadWhiteListManagementTableViewCo3CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadWhiteListManagementTableViewCo3CustomizeController {

    @Autowired
    private LoadWhiteListManagementTableViewCo3CustomizeService loadWhiteListManagementTableViewCo3CustomizeService;

    @PostMapping("/api/lcplogics/loadWhiteListManagementTableViewCo3")
    public ApiReturn<AnonymousStructure_7DF0AA99FAABD036E45CABE710288698> loadWhiteListManagementTableViewCo3(@RequestBody LoadWhiteListManagementTableViewCo3CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadWhiteListManagementTableViewCo3CustomizeService.loadWhiteListManagementTableViewCo3(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
