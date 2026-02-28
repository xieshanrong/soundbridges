package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetExpireYunPanCopyCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetExpireYunPanCopyCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetExpireYunPanCopyCustomizeController {

    @Autowired
    private GetExpireYunPanCopyCustomizeService getExpireYunPanCopyCustomizeService;

    @PostMapping("/api/lcplogics/getExpireYunPanCopy")
    public ApiReturn<String> getExpireYunPanCopy(@RequestBody GetExpireYunPanCopyCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getExpireYunPanCopyCustomizeService.getExpireYunPanCopy(body.getPh()));
    } 

}
