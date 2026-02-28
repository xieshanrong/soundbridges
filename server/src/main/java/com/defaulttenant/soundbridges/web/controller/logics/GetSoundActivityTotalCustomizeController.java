package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.entities.SoundActivityEntity; 
import com.defaulttenant.soundbridges.service.logics.GetSoundActivityTotalCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetSoundActivityTotalCustomizeController {

    @Autowired
    private GetSoundActivityTotalCustomizeService getSoundActivityTotalCustomizeService;

    @PostMapping("/api/lcplogics/getSoundActivityTotal")
    public ApiReturn<List<SoundActivityEntity>> getSoundActivityTotal() throws Exception {
        return ApiReturn.of(getSoundActivityTotalCustomizeService.getSoundActivityTotal());
    } 

}
