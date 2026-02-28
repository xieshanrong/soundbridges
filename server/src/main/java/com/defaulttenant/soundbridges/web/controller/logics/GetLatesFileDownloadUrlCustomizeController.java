package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.ShareBlessingRecordStructure; 
import com.defaulttenant.soundbridges.service.logics.GetLatesFileDownloadUrlCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetLatesFileDownloadUrlCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetLatesFileDownloadUrlCustomizeController {

    @Autowired
    private GetLatesFileDownloadUrlCustomizeService getLatesFileDownloadUrlCustomizeService;

    @PostMapping("/api/lcplogics/getLatesFileDownloadUrl")
    public ApiReturn<ShareBlessingRecordStructure> getLatesFileDownloadUrl(@RequestBody GetLatesFileDownloadUrlCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getLatesFileDownloadUrlCustomizeService.getLatesFileDownloadUrl(body.getBlessingRecordId()));
    } 

}
