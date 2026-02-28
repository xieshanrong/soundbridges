package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.GetNovelChapterTotalByNovelIdCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetNovelChapterTotalByNovelIdCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetNovelChapterTotalByNovelIdCustomizeController {

    @Autowired
    private GetNovelChapterTotalByNovelIdCustomizeService getNovelChapterTotalByNovelIdCustomizeService;

    @PostMapping("/api/lcplogics/getNovelChapterTotalByNovelId")
    public ApiReturn<Long> getNovelChapterTotalByNovelId(@RequestBody GetNovelChapterTotalByNovelIdCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getNovelChapterTotalByNovelIdCustomizeService.getNovelChapterTotalByNovelId(body.getNovelId()));
    } 

}
