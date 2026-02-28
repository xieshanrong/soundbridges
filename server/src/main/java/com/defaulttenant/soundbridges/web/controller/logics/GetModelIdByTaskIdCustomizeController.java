package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6951ABF9297B16DD39569792BBDC5721; 
import com.defaulttenant.soundbridges.service.logics.GetModelIdByTaskIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetModelIdByTaskIdCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetModelIdByTaskIdCustomizeController {

    @Autowired
    private GetModelIdByTaskIdCustomizeService getModelIdByTaskIdCustomizeService;

    @PostMapping("/api/lcplogics/getModelIdByTaskId")
    public ApiReturn<List<AnonymousStructure_6951ABF9297B16DD39569792BBDC5721>> getModelIdByTaskId(@RequestBody GetModelIdByTaskIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getModelIdByTaskIdCustomizeService.getModelIdByTaskId(body.getTaskId()));
    } 

}
