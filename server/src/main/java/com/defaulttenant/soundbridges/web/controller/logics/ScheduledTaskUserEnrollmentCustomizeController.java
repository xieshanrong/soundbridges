package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.ScheduledTaskUserEnrollmentCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class ScheduledTaskUserEnrollmentCustomizeController {

    @Autowired
    private ScheduledTaskUserEnrollmentCustomizeService scheduledTaskUserEnrollmentCustomizeService;

    @PostMapping("/api/lcplogics/scheduledTaskUserEnrollment")
    public void scheduledTaskUserEnrollment() throws Exception {
        scheduledTaskUserEnrollmentCustomizeService.scheduledTaskUserEnrollment();
    } 

}
