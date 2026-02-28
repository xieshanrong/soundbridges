package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.ActionRecordTypeEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.ActionRecordParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.FileUploadRecordRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.FileUploadRecordVoStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_97EC8E2B34A721F62683685986E031A3; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.javalogic.Md5HexService; 
import com.defaulttenant.soundbridges.repository.GetFileUploadRecordCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetFileUploadRecordCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private Md5HexService md5HexService;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetGeneralModelUrlCustomizeService getGeneralModelUrlCustomizeService;

    @Autowired
    private GetFileUploadRecordCustomizeServiceMapper getFileUploadRecordCustomizeServiceMapper;

    @Autowired
    private NewCreateActionRecordCustomizeService newCreateActionRecordCustomizeService;

    public FileUploadRecordRspStructure getFileUploadRecord(FileUploadRecordVoStructure vo, String traceId, String timestamp) {
        List<AnonymousStructure_97EC8E2B34A721F62683685986E031A3> rsp = new ArrayList<>();
        String originalDataStr = "";
        String joinStr = "";
        String mdSign = "";
        ActionRecordParamStructure paramBody = new ActionRecordParamStructure();
        String generalPh = "";
        FileUploadRecordRspStructure result = new FileUploadRecordRspStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("训推获取跟读记录入参：")).append(Buildins.function().toString(JacksonUtils.toJson(vo))).append(Buildins.function().toString("，请求头：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("，")).append(Buildins.function().toString(timestamp)).toString()));
        originalDataStr = JacksonUtils.toJson(vo.originalData); 
        joinStr = new StringBuilder().append(Buildins.function().toString("PLATFORM1031")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString(timestamp)).append(Buildins.function().toString(originalDataStr)).toString(); 
        mdSign = md5HexService.md5Hex(joinStr); 
        if ((Buildins.function().equals(vo.sign, mdSign))) {
            if (Buildins.function().hasValue(vo.originalData.phone)) {
                generalPh = aesEncService.aesEnc(naslConfigurationComponent.getCustomConfig("generalModelPh")); 
                if ((Buildins.function().equals(generalPh, vo.originalData.phone))) {
                    result = getGeneralModelUrlCustomizeService.getGeneralModelUrl(); 
                    return result;
                } else {
                } 

                rsp = getFileUploadRecordCustomizeServiceMapper.getSql1(vo); 
                if ((Buildins.function().length(rsp).compareTo(0L) > 0)) {
                    paramBody.logContent = new StringBuilder().append(Buildins.function().toString("入参：encPh：")).append(Buildins.function().toString(vo.originalData.phone)).append(Buildins.function().toString("、startTime：")).append(Buildins.function().toString(Buildins.function().listHead(rsp).createdTime)).append(Buildins.function().toString("、endTime：")).append(Buildins.function().toString(Buildins.function().listLast(rsp).createdTime)).append(Buildins.function().toString("，结果数据量：")).append(Buildins.function().toString(Buildins.function().length(rsp))).toString(); 
                    paramBody.userId = "PLATFORM1031"; 
                    paramBody.type = ActionRecordTypeEnumEnum.FIELD_17; 

                    newCreateActionRecordCustomizeService.newCreateActionRecord(paramBody);
                    result.rspData = rsp; 
                    result.resultCode = "00000"; 
                    result.msg = "成功"; 

                } else {
                    result.msg = "暂无数据"; 
                    result.resultCode = "400"; 

                } 

            } else {
                result.msg = "手机号不能为空"; 
                result.resultCode = "400"; 

            } 

        } else {
            result.msg = "签名校验失败"; 
            result.resultCode = "A900007"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("获取跟读记录入参：")).append(Buildins.function().toString(JacksonUtils.toJson(vo))).append(Buildins.function().toString("，响应为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
