package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2; 
import com.defaulttenant.soundbridges.service.logics.LoadBlessingTemplatePageTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadBlessingTemplatePageTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadBlessingTemplatePageTableViewCo1CustomizeController {

    @Autowired
    private LoadBlessingTemplatePageTableViewCo1CustomizeService loadBlessingTemplatePageTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadBlessingTemplatePageTableViewCo1")
    public ApiReturn<AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2> loadBlessingTemplatePageTableViewCo1(@RequestBody LoadBlessingTemplatePageTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadBlessingTemplatePageTableViewCo1CustomizeService.loadBlessingTemplatePageTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
