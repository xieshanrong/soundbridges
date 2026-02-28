package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1AFDE41899B609758CEE0F8E43277CE1; 
import com.defaulttenant.soundbridges.service.logics.GetNovelChapterReadCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetNovelChapterReadCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetNovelChapterReadCustomizeController {

    @Autowired
    private GetNovelChapterReadCustomizeService getNovelChapterReadCustomizeService;

    @PostMapping("/api/lcplogics/getNovelChapterRead")
    public ApiReturn<AnonymousStructure_1AFDE41899B609758CEE0F8E43277CE1> getNovelChapterRead(@RequestBody GetNovelChapterReadCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getNovelChapterReadCustomizeService.getNovelChapterRead(body.getNovelChapterId()));
    } 

}
