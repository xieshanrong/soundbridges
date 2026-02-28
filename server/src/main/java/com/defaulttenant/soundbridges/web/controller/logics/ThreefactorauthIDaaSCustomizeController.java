package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.IDaaS.ApiReturnOfGetThreeCertificatePersonStructure; 
import com.defaulttenant.soundbridges.service.logics.ThreefactorauthIDaaSCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.ThreefactorauthIDaaSCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class ThreefactorauthIDaaSCustomizeController {

    @Autowired
    private ThreefactorauthIDaaSCustomizeService threefactorauthIDaaSCustomizeService;

    @PostMapping("/api/lcplogics/threefactorauthIDaaS")
    public ApiReturn<ApiReturnOfGetThreeCertificatePersonStructure> threefactorauthIDaaS(@RequestBody ThreefactorauthIDaaSCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(threefactorauthIDaaSCustomizeService.threefactorauthIDaaS(body.getUserData()));
    } 

}
