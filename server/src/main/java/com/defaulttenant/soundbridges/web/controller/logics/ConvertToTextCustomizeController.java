package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.ConvertToTextCustomizeService; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.ConvertToTextCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class ConvertToTextCustomizeController {

    @Autowired
    private ConvertToTextCustomizeService convertToTextCustomizeService;

    @PostMapping("/api/lcplogics/convertToText")
    public void convertToText(@RequestBody ConvertToTextCustomizeControllerDto body) throws Exception {
        convertToTextCustomizeService.convertToText(body.getText());
    } 

}
