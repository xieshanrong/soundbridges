package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0438DA8A5ACDAB3078E7CE2869F65250; 
import com.defaulttenant.soundbridges.service.logics.FetchCurUserSessionContentPageCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.FetchCurUserSessionContentPageCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class FetchCurUserSessionContentPageCustomizeController {

    @Autowired
    private FetchCurUserSessionContentPageCustomizeService fetchCurUserSessionContentPageCustomizeService;

    @PostMapping("/api/lcplogics/fetchCurUserSessionContentPage")
    public ApiReturn<AnonymousStructure_0438DA8A5ACDAB3078E7CE2869F65250> fetchCurUserSessionContentPage(@RequestBody FetchCurUserSessionContentPageCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(fetchCurUserSessionContentPageCustomizeService.fetchCurUserSessionContentPage(body.getSessionId(), body.getPage(), body.getSize(), body.getType(), body.getCreatedTime(), body.getSessionType()));
    } 

}
