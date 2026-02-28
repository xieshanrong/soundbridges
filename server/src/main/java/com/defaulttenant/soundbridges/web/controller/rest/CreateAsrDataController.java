package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.entities.AsrMultiModelDataEntity; 
import com.defaulttenant.soundbridges.service.logics.CreateAsrMultiModelDataCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateAsrDataController {

    @Autowired
    private CreateAsrMultiModelDataCustomizeService createAsrMultiModelDataCustomizeService;

    @PostMapping("/rest/createAsrData")
    public AsrMultiModelDataEntity createAsrData(@RequestBody AsrMultiModelDataEntity param) throws Exception {
        return createAsrMultiModelDataCustomizeService.createAsrMultiModelData(param);
    } 

}
