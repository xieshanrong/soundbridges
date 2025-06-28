package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.service.entities.NewCallIdentifierEntityService; 
import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgSettingEntity; 
import com.defaulttenant.soundbridges.domain.entities.NewCallIdentifierEntity; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.domain.structure.NewCallRspStructure; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetMessageIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetOpneningGDMSettingInfoByPhoneCustomizeService getOpneningGDMSettingInfoByPhoneCustomizeService;

    @Autowired
    private NewCallIdentifierEntityService newCallIdentifierEntityService;

    public NewCallRspStructure getMessageId(NewCallReqStructure vo) {
        LambdaParamWrapper<NewCallReqStructure> voWrapper = new LambdaParamWrapper<>(vo);
        GuaranteedDeliveryMsgSettingEntity rsp = new GuaranteedDeliveryMsgSettingEntity();
        NewCallRspStructure result = new NewCallRspStructure();
        rsp = getOpneningGDMSettingInfoByPhoneCustomizeService.getOpneningGDMSettingInfoByPhone(voWrapper.param.phone); 
        newCallIdentifierEntityService.create(CommonFunctionUtil.newWithInitiation(new NewCallIdentifierEntity(), _bean1 -> {
    _bean1.callIdentifier = voWrapper.param.callIdentifier; 
    _bean1.party = voWrapper.param.party; 
    _bean1.ph = voWrapper.param.phone; 
} ));
        result.messageTemplateId = rsp.templateId; 

        return result;
    } 

}
