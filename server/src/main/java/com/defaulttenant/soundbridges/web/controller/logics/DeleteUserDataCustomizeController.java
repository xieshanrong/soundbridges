package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.DeleteUserDataCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DeleteUserDataCustomizeController {

    @Autowired
    private DeleteUserDataCustomizeService deleteUserDataCustomizeService;

    @PostMapping("/api/lcplogics/deleteUserData")
    public void deleteUserData() throws Exception {
        deleteUserDataCustomizeService.deleteUserData();
    } 

}
