package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.NumStructureStructure; 
import com.defaulttenant.soundbridges.service.logics.GetCateNumListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetCateNumListCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCateNumListCustomizeController {

    @Autowired
    private GetCateNumListCustomizeService getCateNumListCustomizeService;

    @PostMapping("/api/lcplogics/getCateNumList")
    public ApiReturn<List<NumStructureStructure>> getCateNumList(@RequestBody GetCateNumListCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getCateNumListCustomizeService.getCateNumList(body.getCategory()));
    } 

}
