package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.RecruitmentInvitationInforResultStructure; 
import com.defaulttenant.soundbridges.service.logics.GetRecruitmentInvitationInforCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetRecruitmentInvitationInforCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetRecruitmentInvitationInforCustomizeController {

    @Autowired
    private GetRecruitmentInvitationInforCustomizeService getRecruitmentInvitationInforCustomizeService;

    @PostMapping("/api/lcplogics/getRecruitmentInvitationInfor")
    public ApiReturn<RecruitmentInvitationInforResultStructure> getRecruitmentInvitationInfor(@RequestBody GetRecruitmentInvitationInforCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getRecruitmentInvitationInforCustomizeService.getRecruitmentInvitationInfor(body.getUserId()));
    } 

}
