package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_22A5CD04CAA025E4E89B1C2D21AE0E65; 
import com.defaulttenant.soundbridges.service.logics.GetBlessingRecordsPageDataCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.GetBlessingRecordsPageDataCustomizeControllerDto; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetBlessingRecordsPageDataCustomizeController {

    @Autowired
    private GetBlessingRecordsPageDataCustomizeService getBlessingRecordsPageDataCustomizeService;

    @PostMapping("/api/lcplogics/getBlessingRecordsPageData")
    public ApiReturn<AnonymousStructure_22A5CD04CAA025E4E89B1C2D21AE0E65> getBlessingRecordsPageData(@RequestBody GetBlessingRecordsPageDataCustomizeControllerDto body) throws Exception {
        return ApiReturn.of(getBlessingRecordsPageDataCustomizeService.getBlessingRecordsPageData(body.getPage(), body.getSize(), body.getBlessingRecordId()));
    } 

}
