package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.NewCallRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetMessageIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetOpneningGDMSettingInfoByPhoneCustomizeService getOpneningGDMSettingInfoByPhoneCustomizeService;

    public NewCallRspStructure getMessageId(NewCallReqStructure vo) {
        AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA rsp = new AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA();
        NewCallRspStructure result = new NewCallRspStructure();
        rsp = getOpneningGDMSettingInfoByPhoneCustomizeService.getOpneningGDMSettingInfoByPhone(vo.phone); 
        result.messageTemplateId = rsp.templateId; 

        return result;
    } 

}
