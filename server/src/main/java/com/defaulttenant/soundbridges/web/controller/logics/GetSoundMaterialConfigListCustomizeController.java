package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DD54CC90DEC36075580F1645F71B1EC0; 
import com.defaulttenant.soundbridges.service.logics.GetSoundMaterialConfigListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetSoundMaterialConfigListCustomizeController {

    @Autowired
    private GetSoundMaterialConfigListCustomizeService getSoundMaterialConfigListCustomizeService;

    @PostMapping("/api/lcplogics/getSoundMaterialConfigList")
    public ApiReturn<List<AnonymousStructure_DD54CC90DEC36075580F1645F71B1EC0>> getSoundMaterialConfigList() throws Exception {
        return ApiReturn.of(getSoundMaterialConfigListCustomizeService.getSoundMaterialConfigList());
    } 

}
