package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6583170340A046BBFD1A6CB324D847F6; 
import com.defaulttenant.soundbridges.repository.GetDictIntegerValueCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetDictIntegerValueCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetDictIntegerValueCustomizeServiceMapper getDictIntegerValueCustomizeServiceMapper;

    public Long getDictIntegerValue(String key, String groupKey, Long defaultValue) {
        List<AnonymousStructure_6583170340A046BBFD1A6CB324D847F6> List = new ArrayList<>();
        AnonymousStructure_6583170340A046BBFD1A6CB324D847F6 SysDictItem = new AnonymousStructure_6583170340A046BBFD1A6CB324D847F6();
        Long result = 0L;
        result = defaultValue; 
        if (Buildins.function().hasValue(key)) {
        } else {
            return result;
        } 

        if (Buildins.function().hasValue(groupKey)) {
        } else {
            return result;
        } 

        List = getDictIntegerValueCustomizeServiceMapper.getAnonymousStructure_6583170340A046BBFD1A6CB324D847F6(key, groupKey); 
        if ((Buildins.function().hasValue(List) && (Buildins.function().equals(Buildins.function().length(List), 1L)))) {
            SysDictItem = Buildins.function().get(List, 0L); 
            result = Buildins.function().convert(SysDictItem.sysDictItem.dict_value, Long.class); 
        } else {
        } 

        return result;
    } 

}
