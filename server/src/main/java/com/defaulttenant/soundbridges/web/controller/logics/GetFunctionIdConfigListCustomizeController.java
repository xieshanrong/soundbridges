package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D700819DA86A160D128E4042F9A4A049; 
import com.defaulttenant.soundbridges.service.logics.GetFunctionIdConfigListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetFunctionIdConfigListCustomizeController {

    @Autowired
    private GetFunctionIdConfigListCustomizeService getFunctionIdConfigListCustomizeService;

    @PostMapping("/api/lcplogics/getFunctionIdConfigList")
    public ApiReturn<List<AnonymousStructure_D700819DA86A160D128E4042F9A4A049>> getFunctionIdConfigList() throws Exception {
        return ApiReturn.of(getFunctionIdConfigListCustomizeService.getFunctionIdConfigList());
    } 

}
