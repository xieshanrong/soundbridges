package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.ShareReqStructure; 
import com.defaulttenant.soundbridges.service.logics.UpdateShareCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class UpdateShareController {

    @Autowired
    private UpdateShareCustomizeService updateShareCustomizeService;

    @PostMapping("/rest/updateShare")
    public void updateShare(@RequestBody ShareReqStructure vo) throws Exception {
        updateShareCustomizeService.updateShare(vo);
    } 

}
