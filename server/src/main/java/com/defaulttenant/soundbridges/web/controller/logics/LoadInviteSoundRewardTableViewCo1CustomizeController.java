package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_46FE8A6515A6F181964FE89A96C60580; 
import com.defaulttenant.soundbridges.service.logics.LoadInviteSoundRewardTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadInviteSoundRewardTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadInviteSoundRewardTableViewCo1CustomizeController {

    @Autowired
    private LoadInviteSoundRewardTableViewCo1CustomizeService loadInviteSoundRewardTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadInviteSoundRewardTableViewCo1")
    public ApiReturn<AnonymousStructure_46FE8A6515A6F181964FE89A96C60580> loadInviteSoundRewardTableViewCo1(@RequestBody LoadInviteSoundRewardTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadInviteSoundRewardTableViewCo1CustomizeService.loadInviteSoundRewardTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
