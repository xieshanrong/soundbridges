package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9A9F00CFE542C32E2FD7055EC752D98F; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E567A3002B3B9002ECDB45BA330722AB; 
import com.defaulttenant.soundbridges.repository.QueryLatestReadCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class QueryLatestReadCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private QueryLatestReadCustomizeServiceMapper queryLatestReadCustomizeServiceMapper;

    public AnonymousStructure_9A9F00CFE542C32E2FD7055EC752D98F queryLatestRead(String materialId) {
        List<AnonymousStructure_E567A3002B3B9002ECDB45BA330722AB> list = new ArrayList<>();
        Long id = 0L;
        AnonymousStructure_E567A3002B3B9002ECDB45BA330722AB head = new AnonymousStructure_E567A3002B3B9002ECDB45BA330722AB();
        String userid = "";
        AnonymousStructure_9A9F00CFE542C32E2FD7055EC752D98F result = new AnonymousStructure_9A9F00CFE542C32E2FD7055EC752D98F();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        id = Buildins.function().convert(materialId, Long.class); 
        list = queryLatestReadCustomizeServiceMapper.getAnonymousStructure_E567A3002B3B9002ECDB45BA330722AB(id, userid); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            head = Buildins.function().listHead(list); 
            result = head.materialRecordFrequency; 
        } else {
        } 

        return result;
    } 

}
