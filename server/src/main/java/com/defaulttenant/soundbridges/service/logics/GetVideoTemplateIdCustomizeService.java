package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.service.entities.NewCallIdentifierEntityService; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsSettingEntity; 
import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_58DA9706F91775903B6422D7209DA239; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.domain.structure.NewCallRspStructure; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetVideoTemplateIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCallIdentifierCustomizeService getCallIdentifierCustomizeService;

    @Autowired
    private GetOpneningVBCardSettingInfoByPhoneCustomizeService getOpneningVBCardSettingInfoByPhoneCustomizeService;

    @Autowired
    private NewCallIdentifierEntityService newCallIdentifierEntityService;

    public NewCallRspStructure getVideoTemplateId(NewCallReqStructure vo) {
        VideoBusinessCardsSettingEntity rsp = new VideoBusinessCardsSettingEntity();
        AnonymousStructure_58DA9706F91775903B6422D7209DA239 phRsp = new AnonymousStructure_58DA9706F91775903B6422D7209DA239();
        NewCallRspStructure result = new NewCallRspStructure();
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("请求视频入参：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(vo))).toString()));
        if (CommonFunctionUtil.hasValue(vo.callIdentifier)) {
            phRsp = getCallIdentifierCustomizeService.getCallIdentifier(vo.callIdentifier); 
            if (CommonFunctionUtil.hasValue(phRsp)) {
                rsp = getOpneningVBCardSettingInfoByPhoneCustomizeService.getOpneningVBCardSettingInfoByPhone(phRsp.newCallIdentifier.ph); 
                result.videoTemplateId = rsp.templateId; 
                result.party = phRsp.newCallIdentifier.party; 

                newCallIdentifierEntityService.delete(phRsp.newCallIdentifier.id);
            } else {
            } 

        } else {
        } 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("看看视频ID返回：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
