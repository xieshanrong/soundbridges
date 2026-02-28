package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.repository.LCAPGetUserNameListCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetUserNameListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetUserNameListCustomizeServiceMapper lCAPGetUserNameListCustomizeServiceMapper;

    public List<String> lCAPGetUserNameList(String userName) {
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> search = new ArrayList<>();
        List<String> result = new ArrayList<>();
        search = lCAPGetUserNameListCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(); 
        if (Buildins.function().hasValue(search)) {
            result = Buildins.function().listTransform(search, (item) -> item.lCAPUser.userName); 
        } else {
            result = Buildins.function().New(List.class); 
        } 

        result = Buildins.function().listTransform(result, (item) -> Buildins.function().toLower(item)); 
        if (Buildins.function().hasValue(userName)) {
            if (Buildins.function().contains(result, Buildins.function().toLower(userName))) {
                Buildins.function().add(result, userName);
            } else {
            } 

        } else {
        } 

        Buildins.function().listDistinct(result);
        return result;
    } 

}
