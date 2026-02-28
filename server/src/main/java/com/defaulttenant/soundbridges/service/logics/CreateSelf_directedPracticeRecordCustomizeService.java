package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.Self_directedPracticeRecordEntity; 
import com.defaulttenant.soundbridges.service.entities.Self_directedPracticeRecordEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateSelf_directedPracticeRecordCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private Self_directedPracticeRecordEntityService self_directedPracticeRecordEntityService;

    public void createSelf_directedPracticeRecord(String catalogId, String recordAttachmentUrl, String txtUrl) {
        LambdaParamWrapper<String> catalogIdWrapper = new LambdaParamWrapper<>(catalogId);
        LambdaParamWrapper<String> recordAttachmentUrlWrapper = new LambdaParamWrapper<>(recordAttachmentUrl);
        LambdaParamWrapper<String> txtUrlWrapper = new LambdaParamWrapper<>(txtUrl);
        Self_directedPracticeRecordEntity Self_directedPracticeRecord = new Self_directedPracticeRecordEntity();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("catalogId:")).append(Buildins.function().toString(catalogIdWrapper.param)).toString()));
        Self_directedPracticeRecord = self_directedPracticeRecordEntityService.create(Buildins.function().newWithInitiation(new Self_directedPracticeRecordEntity(), _bean1 -> {
    _bean1.userId = GlobalContext.getSessionVariable().currentUser.userId; 
    _bean1.txt = txtUrlWrapper.param; 
    _bean1.recordAttachmentUrl = recordAttachmentUrlWrapper.param; 
    _bean1.catalogId = catalogIdWrapper.param; 
} )); 
        return ;
    } 

}
