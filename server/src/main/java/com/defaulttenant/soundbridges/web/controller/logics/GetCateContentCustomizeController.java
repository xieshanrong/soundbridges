package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A4C474E2E38AB78FD105F6A3C1EFA1EB; 
import com.defaulttenant.soundbridges.service.logics.GetCateContentCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetCateContentCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetCateContentCustomizeController {

    @Autowired
    private GetCateContentCustomizeService getCateContentCustomizeService;

    @PostMapping("/api/lcplogics/getCateContent")
    public ApiReturn<List<AnonymousStructure_A4C474E2E38AB78FD105F6A3C1EFA1EB>> getCateContent(@RequestBody GetCateContentCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getCateContentCustomizeService.getCateContent(body.getId()));
    } 

}
