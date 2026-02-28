package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_76D2D2958D52C0F5889F3B1DA4790750; 
import com.defaulttenant.soundbridges.service.logics.GetMiddleStatisticsDetailCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetMiddleStatisticsDetailCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetMiddleStatisticsDetailCustomizeController {

    @Autowired
    private GetMiddleStatisticsDetailCustomizeService getMiddleStatisticsDetailCustomizeService;

    @PostMapping("/api/lcplogics/getMiddleStatisticsDetail")
    public ApiReturn<List<AnonymousStructure_76D2D2958D52C0F5889F3B1DA4790750>> getMiddleStatisticsDetail(@RequestBody GetMiddleStatisticsDetailCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getMiddleStatisticsDetailCustomizeService.getMiddleStatisticsDetail(body.getFiter()));
    } 

}
