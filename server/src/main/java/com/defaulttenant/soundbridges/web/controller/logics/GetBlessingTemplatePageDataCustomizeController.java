package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2; 
import com.defaulttenant.soundbridges.service.logics.GetBlessingTemplatePageDataCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetBlessingTemplatePageDataCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetBlessingTemplatePageDataCustomizeController {

    @Autowired
    private GetBlessingTemplatePageDataCustomizeService getBlessingTemplatePageDataCustomizeService;

    @PostMapping("/api/lcplogics/getBlessingTemplatePageData")
    public ApiReturn<AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2> getBlessingTemplatePageData(@RequestBody GetBlessingTemplatePageDataCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getBlessingTemplatePageDataCustomizeService.getBlessingTemplatePageData(body.getPage(), body.getSize()));
    } 

}
