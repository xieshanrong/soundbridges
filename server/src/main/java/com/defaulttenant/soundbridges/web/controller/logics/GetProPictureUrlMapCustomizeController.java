package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetProPictureUrlMapCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetProPictureUrlMapCustomizeController {

    @Autowired
    private GetProPictureUrlMapCustomizeService getProPictureUrlMapCustomizeService;

    @PostMapping("/api/lcplogics/getProPictureUrlMap")
    public ApiReturn<Map<String, String>> getProPictureUrlMap() throws Exception {
        return ApiReturn.of(getProPictureUrlMapCustomizeService.getProPictureUrlMap());
    } 

}
