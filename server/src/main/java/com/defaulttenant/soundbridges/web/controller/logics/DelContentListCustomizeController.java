package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.DelContentListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.DelContentListCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DelContentListCustomizeController {

    @Autowired
    private DelContentListCustomizeService delContentListCustomizeService;

    @PostMapping("/api/lcplogics/delContentList")
    public ApiReturn<Long> delContentList(@RequestBody DelContentListCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(delContentListCustomizeService.delContentList(body.getDId()));
    } 

}
