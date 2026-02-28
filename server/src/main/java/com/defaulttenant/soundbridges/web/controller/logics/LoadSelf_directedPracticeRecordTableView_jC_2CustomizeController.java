package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_54CB504C0867004E07C5D028C0BF1C59; 
import com.defaulttenant.soundbridges.service.logics.LoadSelf_directedPracticeRecordTableView_jC_2CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadSelf_directedPracticeRecordTableView_jC_2CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadSelf_directedPracticeRecordTableView_jC_2CustomizeController {

    @Autowired
    private LoadSelf_directedPracticeRecordTableView_jC_2CustomizeService loadSelf_directedPracticeRecordTableView_jC_2CustomizeService;

    @PostMapping("/api/lcplogics/loadSelf_directedPracticeRecordTableView_jC_2")
    public ApiReturn<AnonymousStructure_54CB504C0867004E07C5D028C0BF1C59> loadSelf_directedPracticeRecordTableView_jC_2(@RequestBody LoadSelf_directedPracticeRecordTableView_jC_2CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadSelf_directedPracticeRecordTableView_jC_2CustomizeService.loadSelf_directedPracticeRecordTableView_jC_2(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
