package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ActionRecordTypeEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.ActionRecordParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.FileUploadRecordRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.FileUploadRecordVoStructure; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.javalogic.Md5HexService; 
import com.defaulttenant.soundbridges.repository.GetFileUploadUrlCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import java.math.MathContext; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetFileUploadUrlCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private Md5HexService md5HexService;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetFileUploadUrlCustomizeServiceMapper getFileUploadUrlCustomizeServiceMapper;

    @Autowired
    private NewCreateActionRecordCustomizeService newCreateActionRecordCustomizeService;

    @Autowired
    private LatestFileBatchDownloadUrlCustomizeService latestFileBatchDownloadUrlCustomizeService;

    public FileUploadRecordRspStructure getFileUploadUrl(FileUploadRecordVoStructure vo, String traceId, String timestamp) {
        List<CloudDiskRecordEntity> dataList = new ArrayList<>();
        CloudDiskRecordEntity head = new CloudDiskRecordEntity();
        List<FileUploadRecordEntity> recordList = new ArrayList<>();
        ActionRecordParamStructure paramBody = new ActionRecordParamStructure();
        Long total = 0L;
        Long ifor = 0L;
        Long batchSize = 0L;
        List<FileUploadRecordEntity> cutList = new ArrayList<>();
        String originalDataStr = "";
        String joinStr = "";
        String mdSign = "";
        Long remainder = 0L;
        Long intResult = 0L;
        String generalPh = "";
        FileUploadRecordRspStructure result = new FileUploadRecordRspStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("获取跟读记录url入参：")).append(Buildins.function().toString(JacksonUtils.toJson(vo))).append(Buildins.function().toString("，请求头：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("，")).append(Buildins.function().toString(timestamp)).toString()));
        originalDataStr = JacksonUtils.toJson(vo.originalData); 
        joinStr = new StringBuilder().append(Buildins.function().toString("PLATFORM1031")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString(timestamp)).append(Buildins.function().toString(originalDataStr)).toString(); 
        mdSign = md5HexService.md5Hex(joinStr); 
        if ((Buildins.function().equals(vo.sign, mdSign))) {
            if (Buildins.function().hasValue(vo.originalData.phone)) {
                generalPh = aesEncService.aesEnc(naslConfigurationComponent.getCustomConfig("generalModelPh")); 
                if ((Buildins.function().equals(vo.originalData.phone, generalPh))) {
                    result.resultCode = "00000"; 
                    result.msg = "成功"; 

                    return result;
                } else {
                } 

                dataList = Buildins.function().listTransform(getFileUploadUrlCustomizeServiceMapper.getAnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306(vo), (item) -> item.cloudDiskRecord); 
                if ((Buildins.function().length(dataList).compareTo(0L) > 0)) {
                    head = Buildins.function().listHead(dataList); 
                    if ((head.expireTime.compareTo(Buildins.function().currDateTime("global")) > 0)) {
                        if (Buildins.function().hasValue(head.token)) {
                            recordList = getFileUploadUrlCustomizeServiceMapper.getSql1(vo); 
                            if ((Buildins.function().length(recordList).compareTo(0L) > 0)) {
                                paramBody.type = ActionRecordTypeEnumEnum.FIELD_8; 
                                paramBody.logContent = new StringBuilder().append(Buildins.function().toString("入参：encPh：")).append(Buildins.function().toString(vo.originalData.phone)).append(Buildins.function().toString("、startid：")).append(Buildins.function().toString(Buildins.function().listHead(recordList).id)).append(Buildins.function().toString("、endid：")).append(Buildins.function().toString(Buildins.function().listLast(recordList).id)).append(Buildins.function().toString("，结果数据量：")).append(Buildins.function().toString(Buildins.function().length(recordList))).toString(); 
                                paramBody.userId = "PLATFORM1031"; 

                                newCreateActionRecordCustomizeService.newCreateActionRecord(paramBody);
                                total = Buildins.function().length(recordList); 
                                batchSize = 50L; 
                                intResult = Buildins.function().ceil((BigDecimal.valueOf(total).divide(BigDecimal.valueOf(batchSize), MathContext.DECIMAL128))); 
                                remainder = (total % batchSize); 
                                while ((ifor.compareTo(intResult) < 0)) {
                                    Buildins.function().clear(cutList, "deep");
                                    if ((Buildins.function().equals(ifor, (intResult - 1L)))) {
                                        cutList = Buildins.function().listSlice(recordList, 0L, remainder); 
                                    } else {
                                        cutList = Buildins.function().listSlice(recordList, 0L, batchSize); 
                                    } 

                                    latestFileBatchDownloadUrlCustomizeService.latestFileBatchDownloadUrl(cutList, head.token, head.userId);
                                    ifor = (ifor + 1L); 
                                } 

                                result.resultCode = "00000"; 
                                result.msg = "成功"; 

                            } else {
                                result.resultCode = "00000"; 
                                result.msg = "成功"; 

                            } 

                        } else {
                            result.resultCode = "400"; 
                            result.msg = "云盘授权token为空"; 

                        } 

                    } else {
                        result.resultCode = "400"; 
                        result.msg = "云盘授权已过期"; 

                    } 

                } else {
                    result.resultCode = "400"; 
                    result.msg = "无云盘授权记录"; 

                } 

            } else {
                result.resultCode = "400"; 
                result.msg = "请检查必填项"; 

            } 

        } else {
            result.msg = "签名校验失败"; 
            result.resultCode = "A900007"; 

        } 

        return result;
    } 

}
