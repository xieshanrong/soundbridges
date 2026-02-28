package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.ExpirationDateRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7255863007C8A9A37CF12371385685B6; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.QueryExpirationDateCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class QueryExpirationDateCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private QueryExpirationDateCustomizeServiceMapper queryExpirationDateCustomizeServiceMapper;

    public ExpirationDateRspStructure queryExpirationDate(NewCallReqStructure vo) {
        String aesStr = "";
        List<AnonymousStructure_7255863007C8A9A37CF12371385685B6> list = new ArrayList<>();
        AnonymousStructure_7255863007C8A9A37CF12371385685B6 head = new AnonymousStructure_7255863007C8A9A37CF12371385685B6();
        ExpirationDateRspStructure result = new ExpirationDateRspStructure();
        if (Buildins.function().hasValue(vo.phone)) {
            aesStr = aesEncService.aesEnc(vo.phone); 
            list = queryExpirationDateCustomizeServiceMapper.getAnonymousStructure_7255863007C8A9A37CF12371385685B6(aesStr); 
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(list); 
                result.ph = vo.phone; 
                result.expirationDate = head.newCallSubscriptions.expirationDate; 

            } else {
            } 

        } else {
        } 

        return result;
    } 

}
