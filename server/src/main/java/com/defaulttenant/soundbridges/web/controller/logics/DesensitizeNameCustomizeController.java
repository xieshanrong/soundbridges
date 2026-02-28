package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.javalogic.DesensitizeNameService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.DesensitizeNameCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DesensitizeNameCustomizeController {

    @Autowired
    private DesensitizeNameService desensitizeNameService;

    @PostMapping("/api/lcplogics/desensitizeName")
    public ApiReturn<String> desensitizeName(@RequestBody DesensitizeNameCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(desensitizeNameService.desensitizeName(body.getName()));
    } 

}
