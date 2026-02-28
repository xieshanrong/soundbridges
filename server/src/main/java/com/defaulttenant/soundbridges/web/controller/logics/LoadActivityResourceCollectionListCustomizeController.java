package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3; 
import com.defaulttenant.soundbridges.service.logics.LoadActivityResourceCollectionListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class LoadActivityResourceCollectionListCustomizeController {

    @Autowired
    private LoadActivityResourceCollectionListCustomizeService loadActivityResourceCollectionListCustomizeService;

    @PostMapping("/api/lcplogics/loadActivityResourceCollectionList")
    public ApiReturn<List<AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3>> loadActivityResourceCollectionList() throws Exception {
        return ApiReturn.of(loadActivityResourceCollectionListCustomizeService.loadActivityResourceCollectionList());
    } 

}
