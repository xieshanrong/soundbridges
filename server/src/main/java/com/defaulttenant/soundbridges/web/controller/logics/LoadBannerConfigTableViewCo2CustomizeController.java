package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1F6DDF4C9FA3345F9F56DD8261263FB2; 
import com.defaulttenant.soundbridges.service.logics.LoadBannerConfigTableViewCo2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadBannerConfigTableViewCo2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadBannerConfigTableViewCo2CustomizeController {

    @Autowired
    private LoadBannerConfigTableViewCo2CustomizeService loadBannerConfigTableViewCo2CustomizeService;

    @PostMapping("/api/lcplogics/loadBannerConfigTableViewCo2")
    public ApiReturn<AnonymousStructure_1F6DDF4C9FA3345F9F56DD8261263FB2> loadBannerConfigTableViewCo2(@RequestBody LoadBannerConfigTableViewCo2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadBannerConfigTableViewCo2CustomizeService.loadBannerConfigTableViewCo2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
