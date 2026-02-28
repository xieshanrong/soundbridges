package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B64BD634914AA4A9A5A1160167087986; 
import com.defaulttenant.soundbridges.service.logics.GetSentenceListByTypeCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetSentenceListByTypeCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetSentenceListByTypeCustomizeController {

    @Autowired
    private GetSentenceListByTypeCustomizeService getSentenceListByTypeCustomizeService;

    @PostMapping("/api/lcplogics/getSentenceListByType")
    public ApiReturn<List<AnonymousStructure_B64BD634914AA4A9A5A1160167087986>> getSentenceListByType(@RequestBody GetSentenceListByTypeCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getSentenceListByTypeCustomizeService.getSentenceListByType(body.getType()));
    } 

}
