package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.UpdateUerEnrollmentVerifyCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.UpdateUerEnrollmentVerifyCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class UpdateUerEnrollmentVerifyCustomizeController {

    @Autowired
    private UpdateUerEnrollmentVerifyCustomizeService updateUerEnrollmentVerifyCustomizeService;

    @PostMapping("/api/lcplogics/updateUerEnrollmentVerify")
    public void updateUerEnrollmentVerify(@RequestBody UpdateUerEnrollmentVerifyCustomizeControllerDto body) throws Exception {
        updateUerEnrollmentVerifyCustomizeService.updateUerEnrollmentVerify(body.getActivityId());
    } 

}
