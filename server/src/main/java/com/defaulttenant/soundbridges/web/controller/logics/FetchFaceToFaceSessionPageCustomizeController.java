package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FF9D6F2E89EF899F6718B00EE5079A12; 
import com.defaulttenant.soundbridges.service.logics.FetchFaceToFaceSessionPageCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.FetchFaceToFaceSessionPageCustomizeControllerDto; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class FetchFaceToFaceSessionPageCustomizeController {

    @Autowired
    private FetchFaceToFaceSessionPageCustomizeService fetchFaceToFaceSessionPageCustomizeService;

    @PostMapping("/api/lcplogics/fetchFaceToFaceSessionPage")
    public ApiReturn<List<AnonymousStructure_FF9D6F2E89EF899F6718B00EE5079A12>> fetchFaceToFaceSessionPage(@RequestBody FetchFaceToFaceSessionPageCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(fetchFaceToFaceSessionPageCustomizeService.fetchFaceToFaceSessionPage(body.getPage(), body.getSize(), body.getSessionType()));
    } 

}
