package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetUserResourcesLogicCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetUserResourcesLogicCustomizeController {

    @Autowired
    private GetUserResourcesLogicCustomizeService getUserResourcesLogicCustomizeService;

    @PostMapping("/api/lcplogics/getUserResourcesLogic")
    public void getUserResourcesLogic() throws Exception {
        getUserResourcesLogicCustomizeService.getUserResourcesLogic();
    } 

}
