package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.CollectionProgressEntity; 
import com.defaulttenant.soundbridges.service.logics.CreateCollectionProgressCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CreateCollectionProgressCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CreateCollectionProgressCustomizeController {

    @Autowired
    private CreateCollectionProgressCustomizeService createCollectionProgressCustomizeService;

    @PostMapping("/api/lcplogics/createCollectionProgress")
    public ApiReturn<CollectionProgressEntity> createCollectionProgress(@RequestBody CreateCollectionProgressCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(createCollectionProgressCustomizeService.createCollectionProgress(body.getCollectionProgressStatus()));
    } 

}
