package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6; 
import com.defaulttenant.soundbridges.service.logics.ExportSmsSendRecordCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.ExportSmsSendRecordCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class ExportSmsSendRecordCustomizeController {

    @Autowired
    private ExportSmsSendRecordCustomizeService exportSmsSendRecordCustomizeService;

    @PostMapping("/api/lcplogics/exportSmsSendRecord")
    public ApiReturn<List<AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6>> exportSmsSendRecord(@RequestBody ExportSmsSendRecordCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(exportSmsSendRecordCustomizeService.exportSmsSendRecord(body.getFilter(), body.getStartTime(), body.getEndTime()));
    } 

}
