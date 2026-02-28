package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.BlessingRecordsEntity; 
import com.defaulttenant.soundbridges.service.logics.CreateBlessingRecordsCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateBlessingRecordsCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateBlessingRecordsCustomizeController {

    @Autowired
    private CreateBlessingRecordsCustomizeService createBlessingRecordsCustomizeService;

    @PostMapping("/api/lcplogics/createBlessingRecords")
    public ApiReturn<BlessingRecordsEntity> createBlessingRecords(@RequestBody CreateBlessingRecordsCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createBlessingRecordsCustomizeService.createBlessingRecords(body.getTemplateId(), body.getH5Url(), body.getActiveId(), body.getNickName(), body.getContentId()));
    } 

}
