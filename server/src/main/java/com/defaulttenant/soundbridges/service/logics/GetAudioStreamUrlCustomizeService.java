package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.NewCallRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.GetAudioStreamUrlCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetAudioStreamUrlCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private GetCallIdentifierCustomizeService getCallIdentifierCustomizeService;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private GetAudioStreamUrlCustomizeServiceMapper getAudioStreamUrlCustomizeServiceMapper;

    public NewCallRspStructure getAudioStreamUrl(NewCallReqStructure req) {
        AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5 rsp = new AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5();
        List<AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5> list = new ArrayList<>();
        AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5 sel = new AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5();
        NewCallRspStructure result = new NewCallRspStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("获取音频入参：")).append(Buildins.function().toString(JacksonUtils.toJson(req))).toString()));
        req.phone = aesEncService.aesEnc(req.phone); 
        if (Buildins.function().hasValue(req.callIdentifier)) {
            rsp = getCallIdentifierCustomizeService.getCallIdentifier(req.callIdentifier); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("音频list返回：")).append(Buildins.function().toString(rsp)).toString()));
            if (Buildins.function().hasValue(rsp)) {
                result.audioStreamUrl = rsp.newCallIdentifier.audioAtreamUrl; 
                result.translateId = rsp.newCallIdentifier.translateId; 
                result.otherTranslateId = rsp.newCallIdentifier.otherTranslateId; 
                result.controlApplicationUrl = rsp.newCallIdentifier.controlApplicationUrl; 
                result.otherControlApplicationUrl = rsp.newCallIdentifier.otherControlApplicationUrl; 
                result.party = rsp.newCallIdentifier.party; 
                result.videoApplicationStreamUrl = rsp.newCallIdentifier.videoAppStreamUrl; 
                result.audioApplicationStreamUrl = rsp.newCallIdentifier.audioAppStreamUrl; 
                result.otherVideoApplicationStreamUrl = rsp.newCallIdentifier.otherVideoAppStreamUrl; 
                result.otherAudioApplicationStreamUrl = rsp.newCallIdentifier.otherAudioAppStreamUrl; 
                result.ph = aesDecService.aesDec(rsp.newCallIdentifier.ph); 
                result.otherPh = aesDecService.aesDec(rsp.newCallIdentifier.otherPh); 

            } else {
            } 

        } else {
        } 

        if (Buildins.function().hasValue(req.phone)) {
            list = getAudioStreamUrlCustomizeServiceMapper.getAnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5(req); 
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                sel = Buildins.function().listHead(list); 
                result.party = sel.newCallIdentifier.party; 
                result.audioStreamUrl = sel.newCallIdentifier.audioAtreamUrl; 
                result.videoApplicationStreamUrl = sel.newCallIdentifier.videoAppStreamUrl; 
                result.audioApplicationStreamUrl = sel.newCallIdentifier.audioAppStreamUrl; 
                result.otherVideoApplicationStreamUrl = sel.newCallIdentifier.otherVideoAppStreamUrl; 
                result.otherAudioApplicationStreamUrl = sel.newCallIdentifier.otherAudioAppStreamUrl; 
                result.controlApplicationUrl = sel.newCallIdentifier.controlApplicationUrl; 
                result.otherControlApplicationUrl = sel.newCallIdentifier.otherControlApplicationUrl; 
                result.translateId = sel.newCallIdentifier.translateId; 
                result.otherTranslateId = sel.newCallIdentifier.otherTranslateId; 
                result.ph = aesDecService.aesDec(rsp.newCallIdentifier.ph); 
                result.otherPh = aesDecService.aesDec(rsp.newCallIdentifier.otherPh); 

            } else {
            } 

        } else {
        } 

        return result;
    } 

}
