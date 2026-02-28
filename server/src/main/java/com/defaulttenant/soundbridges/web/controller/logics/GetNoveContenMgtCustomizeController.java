package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2DD5882270AD450F0AA33CAB127C722C; 
import com.defaulttenant.soundbridges.service.logics.GetNoveContenMgtCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetNoveContenMgtCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetNoveContenMgtCustomizeController {

    @Autowired
    private GetNoveContenMgtCustomizeService getNoveContenMgtCustomizeService;

    @PostMapping("/api/lcplogics/getNoveContenMgt")
    public ApiReturn<List<AnonymousStructure_2DD5882270AD450F0AA33CAB127C722C>> getNoveContenMgt(@RequestBody GetNoveContenMgtCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getNoveContenMgtCustomizeService.getNoveContenMgt(body.getChapterId(), body.getContenIndex()));
    } 

}
