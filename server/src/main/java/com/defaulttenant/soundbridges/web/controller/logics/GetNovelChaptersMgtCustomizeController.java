package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7A5C3BE553991415E60723AFF3CCA678; 
import com.defaulttenant.soundbridges.service.logics.GetNovelChaptersMgtCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetNovelChaptersMgtCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetNovelChaptersMgtCustomizeController {

    @Autowired
    private GetNovelChaptersMgtCustomizeService getNovelChaptersMgtCustomizeService;

    @PostMapping("/api/lcplogics/getNovelChaptersMgt")
    public ApiReturn<List<AnonymousStructure_7A5C3BE553991415E60723AFF3CCA678>> getNovelChaptersMgt(@RequestBody GetNovelChaptersMgtCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getNovelChaptersMgtCustomizeService.getNovelChaptersMgt(body.getId()));
    } 

}
