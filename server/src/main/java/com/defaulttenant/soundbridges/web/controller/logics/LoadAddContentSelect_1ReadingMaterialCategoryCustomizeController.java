package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5697BCF75309A084884DC43EC220ACB9; 
import com.defaulttenant.soundbridges.service.logics.LoadAddContentSelect_1ReadingMaterialCategoryCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadAddContentSelect_1ReadingMaterialCategoryCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadAddContentSelect_1ReadingMaterialCategoryCustomizeController {

    @Autowired
    private LoadAddContentSelect_1ReadingMaterialCategoryCustomizeService loadAddContentSelect_1ReadingMaterialCategoryCustomizeService;

    @PostMapping("/api/lcplogics/loadAddContentSelect_1ReadingMaterialCategory")
    public ApiReturn<AnonymousStructure_5697BCF75309A084884DC43EC220ACB9> loadAddContentSelect_1ReadingMaterialCategory(@RequestBody LoadAddContentSelect_1ReadingMaterialCategoryCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadAddContentSelect_1ReadingMaterialCategoryCustomizeService.loadAddContentSelect_1ReadingMaterialCategory(body.getPage(), body.getSize(), body.getFilterText()));
    } 

}
