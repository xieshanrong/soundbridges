package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_324B20DF77326A532457DC455C65A921; 
import com.defaulttenant.soundbridges.service.logics.GetCateNumList2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetCateNumList2CustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCateNumList2CustomizeController {

    @Autowired
    private GetCateNumList2CustomizeService getCateNumList2CustomizeService;

    @PostMapping("/api/lcplogics/getCateNumList2")
    public ApiReturn<List<AnonymousStructure_324B20DF77326A532457DC455C65A921>> getCateNumList2(@RequestBody GetCateNumList2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getCateNumList2CustomizeService.getCateNumList2(body.getCategory()));
    } 

}
