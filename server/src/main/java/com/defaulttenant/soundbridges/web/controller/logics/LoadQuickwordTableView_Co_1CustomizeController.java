package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB; 
import com.defaulttenant.soundbridges.service.logics.LoadQuickwordTableView_Co_1CustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LoadQuickwordTableView_Co_1CustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadQuickwordTableView_Co_1CustomizeController {

    @Autowired
    private LoadQuickwordTableView_Co_1CustomizeService loadQuickwordTableView_Co_1CustomizeService;

    @PostMapping("/api/lcplogics/loadQuickwordTableView_Co_1")
    public ApiReturn<AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB> loadQuickwordTableView_Co_1(@RequestBody LoadQuickwordTableView_Co_1CustomizeControllerDto body) throws Exception {
        return ApiReturn.of(loadQuickwordTableView_Co_1CustomizeService.loadQuickwordTableView_Co_1(body.getPage(), body.getSize(), body.getSort(), body.getOrder(), body.getFilter()));
    } 

}
