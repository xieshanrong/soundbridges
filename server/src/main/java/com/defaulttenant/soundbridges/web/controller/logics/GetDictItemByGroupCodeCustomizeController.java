package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.DictItemResultStructure; 
import com.defaulttenant.soundbridges.service.logics.GetDictItemByGroupCodeCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetDictItemByGroupCodeCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetDictItemByGroupCodeCustomizeController {

    @Autowired
    private GetDictItemByGroupCodeCustomizeService getDictItemByGroupCodeCustomizeService;

    @PostMapping("/api/lcplogics/getDictItemByGroupCode")
    public ApiReturn<DictItemResultStructure> getDictItemByGroupCode(@RequestBody GetDictItemByGroupCodeCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getDictItemByGroupCodeCustomizeService.getDictItemByGroupCode(body.getSysDictGroupCode(), body.getUserId()));
    } 

}
