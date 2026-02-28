package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.repository.LCAPGetUnderlingUserNameByUserIdCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetUnderlingUserNameByUserIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetUnderlingUserNameByUserIdCustomizeServiceMapper lCAPGetUnderlingUserNameByUserIdCustomizeServiceMapper;

    public List<String> lCAPGetUnderlingUserNameByUserId() {
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> search = new ArrayList<>();
        List<String> result = new ArrayList<>();
        if (Buildins.function().hasValue(GlobalContext.getSessionVariable().currentUser.userId)) {
            search = lCAPGetUnderlingUserNameByUserIdCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(GlobalContext.getSessionVariable().currentUser); 
            if (Buildins.function().hasValue(search)) {
                result = Buildins.function().listTransform(search, (item) -> item.lCAPUser.userName); 
            } else {
                result = Buildins.function().New(List.class); 
            } 

            Buildins.function().add(result, GlobalContext.getSessionVariable().currentUser.userName);
        } else {
            result = Buildins.function().New(List.class); 
        } 

        return result;
    } 

}
