package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.DeleteUserDataNewCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DeleteUserDataNewCustomizeController {

    @Autowired
    private DeleteUserDataNewCustomizeService deleteUserDataNewCustomizeService;

    @PostMapping("/api/lcplogics/deleteUserDataNew")
    public void deleteUserDataNew() throws Exception {
        deleteUserDataNewCustomizeService.deleteUserDataNew();
    } 

}
