package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F; 
import com.defaulttenant.soundbridges.service.logics.GetNnoveListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetNnoveListCustomizeController {

    @Autowired
    private GetNnoveListCustomizeService getNnoveListCustomizeService;

    @PostMapping("/api/lcplogics/getNnoveList")
    public ApiReturn<List<AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F>> getNnoveList() throws Exception {
        return ApiReturn.of(getNnoveListCustomizeService.getNnoveList());
    } 

}
