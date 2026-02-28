package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6583170340A046BBFD1A6CB324D847F6; 
import com.defaulttenant.soundbridges.repository.GetSysDictByCodeCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetSysDictByCodeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetSysDictByCodeCustomizeServiceMapper getSysDictByCodeCustomizeServiceMapper;

    public AnonymousStructure_6583170340A046BBFD1A6CB324D847F6 getSysDictByCode(String sysDictGroupCode, String sysDictItemCode) {
        List<AnonymousStructure_6583170340A046BBFD1A6CB324D847F6> resultList = new ArrayList<>();
        AnonymousStructure_6583170340A046BBFD1A6CB324D847F6 result = new AnonymousStructure_6583170340A046BBFD1A6CB324D847F6();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getSysDictByCode入参sysDictGroupCode：")).append(Buildins.function().toString(sysDictGroupCode)).append(Buildins.function().toString("，sysDictItemCode：")).append(Buildins.function().toString(sysDictItemCode)).toString()));
        resultList = getSysDictByCodeCustomizeServiceMapper.getAnonymousStructure_6583170340A046BBFD1A6CB324D847F6(sysDictItemCode, sysDictGroupCode); 
        if ((Buildins.function().length(resultList).compareTo(0L) > 0)) {
            result = Buildins.function().listHead(resultList); 
        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getSysDictByCode回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
