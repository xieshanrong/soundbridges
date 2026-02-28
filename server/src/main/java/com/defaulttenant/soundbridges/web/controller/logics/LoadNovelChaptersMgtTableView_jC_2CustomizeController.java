package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E296D143EE7A388DEB8B1A6E9889EEA8; 
import com.defaulttenant.soundbridges.service.logics.LoadNovelChaptersMgtTableView_jC_2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadNovelChaptersMgtTableView_jC_2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadNovelChaptersMgtTableView_jC_2CustomizeController {

    @Autowired
    private LoadNovelChaptersMgtTableView_jC_2CustomizeService loadNovelChaptersMgtTableView_jC_2CustomizeService;

    @PostMapping("/api/lcplogics/loadNovelChaptersMgtTableView_jC_2")
    public ApiReturn<AnonymousStructure_E296D143EE7A388DEB8B1A6E9889EEA8> loadNovelChaptersMgtTableView_jC_2(@RequestBody LoadNovelChaptersMgtTableView_jC_2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadNovelChaptersMgtTableView_jC_2CustomizeService.loadNovelChaptersMgtTableView_jC_2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
