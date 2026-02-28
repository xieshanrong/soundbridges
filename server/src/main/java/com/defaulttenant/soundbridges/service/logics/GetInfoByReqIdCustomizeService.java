package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.NewCallRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_52ED689006BABB90A88084FDF1C0E70E; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.repository.GetInfoByReqIdCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetInfoByReqIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetInfoByReqIdCustomizeServiceMapper getInfoByReqIdCustomizeServiceMapper;

    @Autowired
    private AesDecService aesDecService;

    public NewCallRspStructure getInfoByReqId(NewCallReqStructure req) {
        List<AnonymousStructure_52ED689006BABB90A88084FDF1C0E70E> list = new ArrayList<>();
        AnonymousStructure_52ED689006BABB90A88084FDF1C0E70E head = new AnonymousStructure_52ED689006BABB90A88084FDF1C0E70E();
        NewCallRspStructure result = new NewCallRspStructure();
        if (Buildins.function().hasValue(req.translateId)) {
            list = getInfoByReqIdCustomizeServiceMapper.getAnonymousStructure_52ED689006BABB90A88084FDF1C0E70E(req); 
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(list); 
                result.party = head.newCallIdentifier.party; 
                result.translateId = head.newCallIdentifier.translateId; 
                result.otherTranslateId = head.newCallIdentifier.otherTranslateId; 
                result.controlApplicationUrl = head.newCallIdentifier.controlApplicationUrl; 
                result.otherControlApplicationUrl = head.newCallIdentifier.otherControlApplicationUrl; 
                result.callIdentifier = head.newCallIdentifier.callIdentifier; 
                result.audioStreamUrl = head.newCallIdentifier.audioAtreamUrl; 
                result.ph = aesDecService.aesDec(head.newCallIdentifier.ph); 
                result.otherPh = aesDecService.aesDec(head.newCallIdentifier.otherPh); 

            } else {
            } 

        } else {
        } 

        return result;
    } 

}
