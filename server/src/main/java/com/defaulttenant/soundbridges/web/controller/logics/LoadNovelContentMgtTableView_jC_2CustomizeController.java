package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2F726B84E9965E9AEB1BF4A5F760AB82; 
import com.defaulttenant.soundbridges.service.logics.LoadNovelContentMgtTableView_jC_2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadNovelContentMgtTableView_jC_2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadNovelContentMgtTableView_jC_2CustomizeController {

    @Autowired
    private LoadNovelContentMgtTableView_jC_2CustomizeService loadNovelContentMgtTableView_jC_2CustomizeService;

    @PostMapping("/api/lcplogics/loadNovelContentMgtTableView_jC_2")
    public ApiReturn<AnonymousStructure_2F726B84E9965E9AEB1BF4A5F760AB82> loadNovelContentMgtTableView_jC_2(@RequestBody LoadNovelContentMgtTableView_jC_2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadNovelContentMgtTableView_jC_2CustomizeService.loadNovelContentMgtTableView_jC_2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
