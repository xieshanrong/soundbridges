package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.enumeration.BannerTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0215DEA12B1C66D35E920FF68341BD1E; 
import com.defaulttenant.soundbridges.service.logics.GetBannerListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetBannerListCustomizeController {

    @Autowired
    private GetBannerListCustomizeService getBannerListCustomizeService;

    @PostMapping("/api/lcplogics/getBannerList")
    public ApiReturn<Map<BannerTypeEnum, List<AnonymousStructure_0215DEA12B1C66D35E920FF68341BD1E>>> getBannerList() throws Exception {
        return ApiReturn.of(getBannerListCustomizeService.getBannerList());
    } 

}
