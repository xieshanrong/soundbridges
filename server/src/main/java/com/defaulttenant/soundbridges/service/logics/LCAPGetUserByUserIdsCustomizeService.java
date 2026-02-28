package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.repository.LCAPGetUserByUserIdsCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetUserByUserIdsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetUserByUserIdsCustomizeServiceMapper lCAPGetUserByUserIdsCustomizeServiceMapper;

    public List<LCAPUser> lCAPGetUserByUserIds(List<String> userIds) {
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> search = new ArrayList<>();
        List<LCAPUser> result = new ArrayList<>();
        if (Buildins.function().hasValue(userIds)) {
            search = lCAPGetUserByUserIdsCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(userIds); 
            if (Buildins.function().hasValue(search)) {
                result = Buildins.function().listTransform(search, (item) -> item.lCAPUser); 
            } else {
                result = Buildins.function().New(List.class); 
            } 

        } else {
            result = Buildins.function().New(List.class); 
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用LCAPGetUserByUserIds：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
