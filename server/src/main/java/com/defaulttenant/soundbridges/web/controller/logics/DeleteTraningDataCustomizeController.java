package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.service.logics.DeleteTraningDataCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class DeleteTraningDataCustomizeController {

    @Autowired
    private DeleteTraningDataCustomizeService deleteTraningDataCustomizeService;

    @PostMapping("/api/lcplogics/deleteTraningData")
    public ApiReturn<String> deleteTraningData() throws Exception {
        return ApiReturn.of(deleteTraningDataCustomizeService.deleteTraningData());
    } 

}
