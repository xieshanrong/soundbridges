package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_986713B39A4F12E15198385F1E7076A0; 
import com.defaulttenant.soundbridges.service.logics.LoadSelfDirectedPracticeConfigTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadSelfDirectedPracticeConfigTableView_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadSelfDirectedPracticeConfigTableView_1CustomizeController {

    @Autowired
    private LoadSelfDirectedPracticeConfigTableView_1CustomizeService loadSelfDirectedPracticeConfigTableView_1CustomizeService;

    @PostMapping("/api/lcplogics/loadSelfDirectedPracticeConfigTableView_1")
    public ApiReturn<AnonymousStructure_986713B39A4F12E15198385F1E7076A0> loadSelfDirectedPracticeConfigTableView_1(@RequestBody LoadSelfDirectedPracticeConfigTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadSelfDirectedPracticeConfigTableView_1CustomizeService.loadSelfDirectedPracticeConfigTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
