package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_64CD902E9A6CAD31D35082EEFF199B53; 
import com.defaulttenant.soundbridges.service.logics.GetCateList1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCateList1CustomizeController {

    @Autowired
    private GetCateList1CustomizeService getCateList1CustomizeService;

    @PostMapping("/api/lcplogics/getCateList1")
    public ApiReturn<List<AnonymousStructure_64CD902E9A6CAD31D35082EEFF199B53>> getCateList1() throws Exception {
        return ApiReturn.of(getCateList1CustomizeService.getCateList1());
    } 

}
