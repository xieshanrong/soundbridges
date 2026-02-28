package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6583170340A046BBFD1A6CB324D847F6; 
import com.defaulttenant.soundbridges.repository.GetProPictureUrlMapCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetProPictureUrlMapCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetProPictureUrlMapCustomizeServiceMapper getProPictureUrlMapCustomizeServiceMapper;

    public Map<String, String> getProPictureUrlMap() {
        List<AnonymousStructure_6583170340A046BBFD1A6CB324D847F6> resultList = new ArrayList<>();
        Map<String, String> mapList = new HashMap<>();
        Map<String, String> result = new HashMap<>();
        resultList = getProPictureUrlMapCustomizeServiceMapper.getAnonymousStructure_6583170340A046BBFD1A6CB324D847F6(); 
        if ((Buildins.function().length(resultList).compareTo(0L) > 0)) {
            for (Long index = 0L; index < resultList.size(); index++) {
                AnonymousStructure_6583170340A046BBFD1A6CB324D847F6 item = resultList.get(index.intValue());
                Buildins.function().mapPut(mapList, item.sysDictItem.dict_code, item.sysDictItem.dict_value);
            } 

            result = mapList; 
        } else {
        } 

        return result;
    } 

}
