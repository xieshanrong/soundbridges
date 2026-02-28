package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.repository.GetUserIdByPhCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetUserIdByPhCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetUserIdByPhCustomizeServiceMapper getUserIdByPhCustomizeServiceMapper;

    public String getUserIdByPh(String ph) {
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> list = new ArrayList<>();
        AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C head = new AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C();
        String result = "";
        if (Buildins.function().hasValue(ph)) {
            list = getUserIdByPhCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(ph); 
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                head = Buildins.function().get(list, 0L); 
                result = head.lCAPUser.userId; 
            } else {
            } 

        } else {
        } 

        return result;
    } 

}
