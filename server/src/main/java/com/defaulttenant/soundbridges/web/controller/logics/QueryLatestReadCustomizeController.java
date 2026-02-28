package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9A9F00CFE542C32E2FD7055EC752D98F; 
import com.defaulttenant.soundbridges.service.logics.QueryLatestReadCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.QueryLatestReadCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class QueryLatestReadCustomizeController {

    @Autowired
    private QueryLatestReadCustomizeService queryLatestReadCustomizeService;

    @PostMapping("/api/lcplogics/queryLatestRead")
    public ApiReturn<AnonymousStructure_9A9F00CFE542C32E2FD7055EC752D98F> queryLatestRead(@RequestBody QueryLatestReadCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(queryLatestReadCustomizeService.queryLatestRead(body.getMaterialId()));
    } 

}
