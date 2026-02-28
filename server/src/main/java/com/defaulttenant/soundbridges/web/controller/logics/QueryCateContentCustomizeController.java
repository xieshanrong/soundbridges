package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.AddCateQuickObjStructure; 
import com.defaulttenant.soundbridges.service.logics.QueryCateContentCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class QueryCateContentCustomizeController {

    @Autowired
    private QueryCateContentCustomizeService queryCateContentCustomizeService;

    @PostMapping("/api/lcplogics/queryCateContent")
    public ApiReturn<List<AddCateQuickObjStructure>> queryCateContent() throws Exception {
        return ApiReturn.of(queryCateContentCustomizeService.queryCateContent());
    } 

}
