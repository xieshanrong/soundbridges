package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.RefreshTemplateCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class RefreshTemplateCustomizeController {

    @Autowired
    private RefreshTemplateCustomizeService refreshTemplateCustomizeService;

    @PostMapping("/api/lcplogics/refreshTemplate")
    public void refreshTemplate() throws Exception {
        refreshTemplateCustomizeService.refreshTemplate();
    } 

}
