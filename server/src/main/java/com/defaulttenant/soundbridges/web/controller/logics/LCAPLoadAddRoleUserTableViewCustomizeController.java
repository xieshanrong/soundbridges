package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.service.logics.LCAPLoadAddRoleUserTableViewCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.LCAPLoadAddRoleUserTableViewCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LCAPLoadAddRoleUserTableViewCustomizeController {

    @Autowired
    private LCAPLoadAddRoleUserTableViewCustomizeService lCAPLoadAddRoleUserTableViewCustomizeService;

    @PostMapping("/api/lcplogics/LCAPLoadAddRoleUserTableView")
    public ApiReturn<List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C>> lCAPLoadAddRoleUserTableView(@RequestBody LCAPLoadAddRoleUserTableViewCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(lCAPLoadAddRoleUserTableViewCustomizeService.lCAPLoadAddRoleUserTableView(body.getUserIds(), body.getRoleId()));
    } 

}
