package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719; 
import com.defaulttenant.soundbridges.service.logics.GetCateListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetCateListCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCateListCustomizeController {

    @Autowired
    private GetCateListCustomizeService getCateListCustomizeService;

    @PostMapping("/api/lcplogics/getCateList")
    public ApiReturn<List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719>> getCateList(@RequestBody GetCateListCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getCateListCustomizeService.getCateList(body.getCategory()));
    } 

}
