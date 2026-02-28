package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7DBFAFA163BF982885CE167662EB218; 
import com.defaulttenant.soundbridges.service.logics.GetUserModelListCustomizeService; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class GetUserModelListCustomizeController {

    @Autowired
    private GetUserModelListCustomizeService getUserModelListCustomizeService;

    @PostMapping("/api/lcplogics/getUserModelList")
    public ApiReturn<List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218>> getUserModelList() throws Exception {
        return ApiReturn.of(getUserModelListCustomizeService.getUserModelList());
    } 

}
