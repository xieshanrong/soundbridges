package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4DBC0B1DA6DD17C3D36789CA1730E5B7; 
import com.defaulttenant.soundbridges.service.logics.LoadAiPromptsConfigPageTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadAiPromptsConfigPageTableView_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadAiPromptsConfigPageTableView_1CustomizeController {

    @Autowired
    private LoadAiPromptsConfigPageTableView_1CustomizeService loadAiPromptsConfigPageTableView_1CustomizeService;

    @PostMapping("/api/lcplogics/loadAiPromptsConfigPageTableView_1")
    public ApiReturn<AnonymousStructure_4DBC0B1DA6DD17C3D36789CA1730E5B7> loadAiPromptsConfigPageTableView_1(@RequestBody LoadAiPromptsConfigPageTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadAiPromptsConfigPageTableView_1CustomizeService.loadAiPromptsConfigPageTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
