package com.defaulttenant.soundbridges.web.controller.logics; 

import com.defaulttenant.soundbridges.domain.ui.Error; 
import com.defaulttenant.soundbridges.functional.FunctionContainer; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.EasyExcelParseBigDataExcelControllerDto; 
import com.google.common.collect.Lists; 
import com.netease.cloud.nasl.java.definition.function.Function1; 
import com.netease.lowcode.extensions.EasyExcelTools; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class EasyExcelParseBigDataExcelController {

    @PostMapping("/api/EasyExcel/parseBigDataExcel")
    public ApiReturn<Object> parseBigDataExcel(@RequestBody EasyExcelParseBigDataExcelControllerDto body) throws Exception {
        return ApiReturn.of(LogicCallUtils.callWithError(() -> EasyExcelTools.nasl$$enhance$$parseBigDataExcel(FunctionContainer.getBean(body.getHandle(), Function1.class), body.getRequest()), false, "", Lists.newArrayList(Error.class)));
    } 

}
