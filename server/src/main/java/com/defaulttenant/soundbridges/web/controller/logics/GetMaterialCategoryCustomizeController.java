package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9136E7C489C4053C7CC04C0172102CA; 
import com.defaulttenant.soundbridges.service.logics.GetMaterialCategoryCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetMaterialCategoryCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetMaterialCategoryCustomizeController {

    @Autowired
    private GetMaterialCategoryCustomizeService getMaterialCategoryCustomizeService;

    @PostMapping("/api/lcplogics/getMaterialCategory")
    public ApiReturn<List<AnonymousStructure_F9136E7C489C4053C7CC04C0172102CA>> getMaterialCategory(@RequestBody GetMaterialCategoryCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getMaterialCategoryCustomizeService.getMaterialCategory(body.getType()));
    } 

}
