package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB; 
import com.defaulttenant.soundbridges.service.logics.LoadQuickContentSelect_Co_1QuickCateCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadQuickContentSelect_Co_1QuickCateCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadQuickContentSelect_Co_1QuickCateCustomizeController {

    @Autowired
    private LoadQuickContentSelect_Co_1QuickCateCustomizeService loadQuickContentSelect_Co_1QuickCateCustomizeService;

    @PostMapping("/api/lcplogics/loadQuickContentSelect_Co_1QuickCate")
    public ApiReturn<AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB> loadQuickContentSelect_Co_1QuickCate(@RequestBody LoadQuickContentSelect_Co_1QuickCateCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadQuickContentSelect_Co_1QuickCateCustomizeService.loadQuickContentSelect_Co_1QuickCate(body.getPage(), body.getSize()));
    } 

}
