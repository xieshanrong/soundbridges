package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.NumStructureStructure; 
import com.defaulttenant.soundbridges.service.logics.GetCateNumList1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetCateNumList1CustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCateNumList1CustomizeController {

    @Autowired
    private GetCateNumList1CustomizeService getCateNumList1CustomizeService;

    @PostMapping("/api/lcplogics/getCateNumList1")
    public ApiReturn<List<NumStructureStructure>> getCateNumList1(@RequestBody GetCateNumList1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getCateNumList1CustomizeService.getCateNumList1(body.getCategory()));
    } 

}
