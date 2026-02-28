package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.NewCallRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetVideoTemplateIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCallIdentifierCustomizeService getCallIdentifierCustomizeService;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private GetOpneningVBCardSettingInfoByPhoneCustomizeService getOpneningVBCardSettingInfoByPhoneCustomizeService;

    public NewCallRspStructure getVideoTemplateId(NewCallReqStructure vo) {
        AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA rsp = new AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA();
        AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5 phRsp = new AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5();
        String ph = "";
        NewCallRspStructure result = new NewCallRspStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("请求视频入参：")).append(Buildins.function().toString(JacksonUtils.toJson(vo))).toString()));
        if (Buildins.function().hasValue(vo.callIdentifier)) {
            phRsp = getCallIdentifierCustomizeService.getCallIdentifier(vo.callIdentifier); 
            if (Buildins.function().hasValue(phRsp)) {
                ph = aesDecService.aesDec(phRsp.newCallIdentifier.ph); 
                rsp = getOpneningVBCardSettingInfoByPhoneCustomizeService.getOpneningVBCardSettingInfoByPhone(ph); 
                result.videoTemplateId = rsp.templateId; 
                result.party = phRsp.newCallIdentifier.party; 
                result.ph = ph; 

            } else {
            } 

        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("看看视频ID返回：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
