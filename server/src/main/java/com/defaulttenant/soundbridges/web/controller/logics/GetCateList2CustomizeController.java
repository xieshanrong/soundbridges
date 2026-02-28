package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719; 
import com.defaulttenant.soundbridges.service.logics.GetCateList2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetCateList2CustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCateList2CustomizeController {

    @Autowired
    private GetCateList2CustomizeService getCateList2CustomizeService;

    @PostMapping("/api/lcplogics/getCateList2")
    public ApiReturn<List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719>> getCateList2(@RequestBody GetCateList2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getCateList2CustomizeService.getCateList2(body.getName()));
    } 

}
