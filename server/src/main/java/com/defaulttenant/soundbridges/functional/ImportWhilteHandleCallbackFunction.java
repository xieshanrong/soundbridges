package com.defaulttenant.soundbridges.functional; 

import com.defaulttenant.soundbridges.service.logics.ImportWhilteHandleCustomizeService; 
import com.netease.cloud.nasl.java.definition.function.Function1; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Component; 

@Component
public class ImportWhilteHandleCallbackFunction implements Function1<List<String>, String>,CallbackFunction{

    @Autowired
ImportWhilteHandleCustomizeService importWhilteHandleCustomizeService;

    @Override
    public String apply(List<String> t) {
        return importWhilteHandleCustomizeService.importWhilteHandle(t);
    } 

}
