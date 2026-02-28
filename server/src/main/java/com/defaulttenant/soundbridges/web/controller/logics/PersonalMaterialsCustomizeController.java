package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684; 
import com.defaulttenant.soundbridges.service.logics.PersonalMaterialsCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class PersonalMaterialsCustomizeController {

    @Autowired
    private PersonalMaterialsCustomizeService personalMaterialsCustomizeService;

    @PostMapping("/api/lcplogics/personalMaterials")
    public ApiReturn<Map<String, List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>>> personalMaterials() throws Exception {
        return ApiReturn.of(personalMaterialsCustomizeService.personalMaterials());
    } 

}
