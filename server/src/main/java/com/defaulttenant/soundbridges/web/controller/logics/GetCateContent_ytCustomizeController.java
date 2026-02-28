package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB; 
import com.defaulttenant.soundbridges.service.logics.GetCateContent_ytCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetCateContent_ytCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCateContent_ytCustomizeController {

    @Autowired
    private GetCateContent_ytCustomizeService getCateContent_ytCustomizeService;

    @PostMapping("/api/lcplogics/getCateContent_yt")
    public ApiReturn<List<AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB>> getCateContent_yt(@RequestBody GetCateContent_ytCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getCateContent_ytCustomizeService.getCateContent_yt(body.getCategoryId(), body.getActivityType()));
    } 

}
