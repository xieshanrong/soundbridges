package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.ConfigActivityResourceCollectionListStructure; 
import com.defaulttenant.soundbridges.service.logics.GetConfigActivityResourceCollectionListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetConfigActivityResourceCollectionListCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetConfigActivityResourceCollectionListCustomizeController {

    @Autowired
    private GetConfigActivityResourceCollectionListCustomizeService getConfigActivityResourceCollectionListCustomizeService;

    @PostMapping("/api/lcplogics/getConfigActivityResourceCollectionList")
    public ApiReturn<ConfigActivityResourceCollectionListStructure> getConfigActivityResourceCollectionList(@RequestBody GetConfigActivityResourceCollectionListCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getConfigActivityResourceCollectionListCustomizeService.getConfigActivityResourceCollectionList(body.getActivityResourceCollectionId()));
    } 

}
