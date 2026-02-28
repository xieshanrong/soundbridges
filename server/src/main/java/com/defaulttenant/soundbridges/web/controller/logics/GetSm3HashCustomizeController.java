package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.javalogic.GetSm3HashService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetSm3HashCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetSm3HashCustomizeController {

    @Autowired
    private GetSm3HashService getSm3HashService;

    @PostMapping("/api/lcplogics/getSm3Hash")
    public ApiReturn<String> getSm3Hash(@RequestBody GetSm3HashCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getSm3HashService.getSm3Hash(body.getData()));
    } 

}
