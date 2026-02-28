package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.NovelChaptersEntity; 
import com.defaulttenant.soundbridges.service.logics.GetNovelChapterBySort_ytCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetNovelChapterBySort_ytCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetNovelChapterBySort_ytCustomizeController {

    @Autowired
    private GetNovelChapterBySort_ytCustomizeService getNovelChapterBySort_ytCustomizeService;

    @PostMapping("/api/lcplogics/getNovelChapterBySort_yt")
    public ApiReturn<NovelChaptersEntity> getNovelChapterBySort_yt(@RequestBody GetNovelChapterBySort_ytCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getNovelChapterBySort_ytCustomizeService.getNovelChapterBySort_yt(body.getSort(), body.getChapterId()));
    } 

}
