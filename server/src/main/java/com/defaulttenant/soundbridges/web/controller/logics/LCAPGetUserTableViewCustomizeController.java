package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7A509C191A2A030F83C3065F63B29F88; 
import com.defaulttenant.soundbridges.service.logics.LCAPGetUserTableViewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPGetUserTableViewCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPGetUserTableViewCustomizeController {

    @Autowired
    private LCAPGetUserTableViewCustomizeService lCAPGetUserTableViewCustomizeService;

    @PostMapping("/api/lcplogics/LCAPGetUserTableView")
    public ApiReturn<AnonymousStructure_7A509C191A2A030F83C3065F63B29F88> lCAPGetUserTableView(@RequestBody LCAPGetUserTableViewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPGetUserTableViewCustomizeService.lCAPGetUserTableView(body.getPage(), body.getSize(), body.getFilter()));
    } 

}
