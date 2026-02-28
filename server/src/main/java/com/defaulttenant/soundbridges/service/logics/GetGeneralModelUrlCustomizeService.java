package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.ActionRecordTypeEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.ActionRecordParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.FileUploadRecordRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_97EC8E2B34A721F62683685986E031A3; 
import com.defaulttenant.soundbridges.repository.GetGeneralModelUrlCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetGeneralModelUrlCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetGeneralModelUrlCustomizeServiceMapper getGeneralModelUrlCustomizeServiceMapper;

    @Autowired
    private NewCreateActionRecordCustomizeService newCreateActionRecordCustomizeService;

    public FileUploadRecordRspStructure getGeneralModelUrl() {
        ActionRecordParamStructure paramBody = new ActionRecordParamStructure();
        List<AnonymousStructure_97EC8E2B34A721F62683685986E031A3> list = new ArrayList<>();
        FileUploadRecordRspStructure result = new FileUploadRecordRspStructure();
        list = Buildins.function().listTransform(getGeneralModelUrlCustomizeServiceMapper.getAnonymousStructure_B5EA8822EE5FF40B4E56D4AFDC3566B7(), (item) -> item.fileUploadRecord); 
        paramBody.logContent = new StringBuilder().append(Buildins.function().toString("通用模型获取跟读记录，结果数据量：")).append(Buildins.function().toString(Buildins.function().length(list))).toString(); 
        paramBody.userId = "PLATFORM1031"; 
        paramBody.type = ActionRecordTypeEnumEnum.FIELD_17; 

        newCreateActionRecordCustomizeService.newCreateActionRecord(paramBody);
        result.rspData = list; 
        result.resultCode = "00000"; 
        result.msg = "成功"; 

        return result;
    } 

}
