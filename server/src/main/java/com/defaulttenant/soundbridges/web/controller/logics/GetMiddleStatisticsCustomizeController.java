package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0792794FC936E4FD2B93A85F751EE150; 
import com.defaulttenant.soundbridges.service.logics.GetMiddleStatisticsCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetMiddleStatisticsCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetMiddleStatisticsCustomizeController {

    @Autowired
    private GetMiddleStatisticsCustomizeService getMiddleStatisticsCustomizeService;

    @PostMapping("/api/lcplogics/getMiddleStatistics")
    public ApiReturn<List<AnonymousStructure_0792794FC936E4FD2B93A85F751EE150>> getMiddleStatistics(@RequestBody GetMiddleStatisticsCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getMiddleStatisticsCustomizeService.getMiddleStatistics(body.getPh()));
    } 

}
