package com.defaulttenant.soundbridges.web.controller.logics; 

import org.springframework.web.bind.annotation.RestController; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8; 
import com.defaulttenant.soundbridges.web.validation.Validation; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadAddContentSelect_1ReadingMaterialCategoryCustomizeControllerDto; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.service.logics.LoadAddContentSelect_1ReadingMaterialCategoryCustomizeService; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import com.defaulttenant.soundbridges.web.validation.ValidationRuleGroup; 

@RestController
public class LoadAddContentSelect_1ReadingMaterialCategoryCustomizeController {

    @Autowired
    private LoadAddContentSelect_1ReadingMaterialCategoryCustomizeService loadAddContentSelect_1ReadingMaterialCategoryCustomizeService;

    @Validation(value = { @ValidationRuleGroup(value = "/dashboard/addContent/0",rules = { }),@ValidationRuleGroup(value = "/dashboard/addContent/1",rules = { })})
    @PostMapping("/api/lcplogics/loadAddContentSelect_1ReadingMaterialCategory")
    public ApiReturn<AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8> loadAddContentSelect_1ReadingMaterialCategory(@RequestBody LoadAddContentSelect_1ReadingMaterialCategoryCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadAddContentSelect_1ReadingMaterialCategoryCustomizeService.loadAddContentSelect_1ReadingMaterialCategory(body.getPage(), body.getSize()));
    } 

}
