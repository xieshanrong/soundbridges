package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5139733EDD6964118FBB58729B37C493; 
import com.defaulttenant.soundbridges.service.logics.LoadVideoBusinessCardsConfigPageTableView_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadVideoBusinessCardsConfigPageTableView_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadVideoBusinessCardsConfigPageTableView_1CustomizeController {

    @Autowired
    private LoadVideoBusinessCardsConfigPageTableView_1CustomizeService loadVideoBusinessCardsConfigPageTableView_1CustomizeService;

    @PostMapping("/api/lcplogics/loadVideoBusinessCardsConfigPageTableView_1")
    public ApiReturn<AnonymousStructure_5139733EDD6964118FBB58729B37C493> loadVideoBusinessCardsConfigPageTableView_1(@RequestBody LoadVideoBusinessCardsConfigPageTableView_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadVideoBusinessCardsConfigPageTableView_1CustomizeService.loadVideoBusinessCardsConfigPageTableView_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
