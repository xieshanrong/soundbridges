package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7C518649CE97B71DA58430D1971A2238; 
import com.defaulttenant.soundbridges.service.logics.LoadMaterialRecordFrequencyTableViewCo1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadMaterialRecordFrequencyTableViewCo1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadMaterialRecordFrequencyTableViewCo1CustomizeController {

    @Autowired
    private LoadMaterialRecordFrequencyTableViewCo1CustomizeService loadMaterialRecordFrequencyTableViewCo1CustomizeService;

    @PostMapping("/api/lcplogics/loadMaterialRecordFrequencyTableViewCo1")
    public ApiReturn<AnonymousStructure_7C518649CE97B71DA58430D1971A2238> loadMaterialRecordFrequencyTableViewCo1(@RequestBody LoadMaterialRecordFrequencyTableViewCo1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadMaterialRecordFrequencyTableViewCo1CustomizeService.loadMaterialRecordFrequencyTableViewCo1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter(), body.getCategoryId()));
    } 

}
