package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.RefreshTemplateModdleCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class RefreshTemplateModdleCustomizeController {

    @Autowired
    private RefreshTemplateModdleCustomizeService refreshTemplateModdleCustomizeService;

    @PostMapping("/api/lcplogics/refreshTemplateModdle")
    public void refreshTemplateModdle() throws Exception {
        refreshTemplateModdleCustomizeService.refreshTemplateModdle();
    } 

}
