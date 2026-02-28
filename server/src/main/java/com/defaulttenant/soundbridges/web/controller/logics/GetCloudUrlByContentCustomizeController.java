package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetCloudUrlByContentCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetCloudUrlByContentCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCloudUrlByContentCustomizeController {

    @Autowired
    private GetCloudUrlByContentCustomizeService getCloudUrlByContentCustomizeService;

    @PostMapping("/api/lcplogics/getCloudUrlByContent")
    public ApiReturn<String> getCloudUrlByContent(@RequestBody GetCloudUrlByContentCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getCloudUrlByContentCustomizeService.getCloudUrlByContent(body.getContentId()));
    } 

}
