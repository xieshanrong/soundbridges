package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetReadingCategoryCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetReadingCategoryCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetReadingCategoryCustomizeController {

    @Autowired
    private GetReadingCategoryCustomizeService getReadingCategoryCustomizeService;

    @PostMapping("/api/lcplogics/getReadingCategory")
    public ApiReturn<String> getReadingCategory(@RequestBody GetReadingCategoryCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getReadingCategoryCustomizeService.getReadingCategory(body.getId()));
    } 

}
