package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ActionRecordTypeEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.ActionRecordParamStructure; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.NewDownAllCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import java.math.MathContext; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class NewDownAllCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private NewDownAllCustomizeServiceMapper newDownAllCustomizeServiceMapper;

    @Autowired
    private CreateActionRecordCustomizeService createActionRecordCustomizeService;

    @Autowired
    private LatestFileBatchDownloadUrlCustomizeService latestFileBatchDownloadUrlCustomizeService;

    public void newDownAll(String phone, ZonedDateTime startTime, ZonedDateTime endTime) {
        List<CloudDiskRecordEntity> dataList = new ArrayList<>();
        CloudDiskRecordEntity head = new CloudDiskRecordEntity();
        String encPh = "";
        List<FileUploadRecordEntity> recordList = new ArrayList<>();
        ActionRecordParamStructure paramBody = new ActionRecordParamStructure();
        Long total = 0L;
        Long ifor = 0L;
        Long batchSize = 0L;
        List<FileUploadRecordEntity> cutList = new ArrayList<>();
        Long intResult = 0L;
        Long remainder = 0L;
        encPh = aesEncService.aesEnc(phone); 
        dataList = Buildins.function().listTransform(newDownAllCustomizeServiceMapper.getAnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306(encPh), (item) -> item.cloudDiskRecord); 
        if ((Buildins.function().length(dataList).compareTo(0L) > 0)) {
            head = Buildins.function().listHead(dataList); 
            if (Buildins.function().hasValue(head.token)) {
                recordList = Buildins.function().listTransform(newDownAllCustomizeServiceMapper.getAnonymousStructure_7CC303023B16FC6482D95AF40ABD7523(head, startTime, endTime), (item) -> item.fileUploadRecord); 
                paramBody.type = ActionRecordTypeEnumEnum.FIELD_8; 
                paramBody.userId = GlobalContext.getSessionVariable().currentUser.userId; 
                paramBody.logContent = new StringBuilder().append(Buildins.function().toString("入参：encPh：")).append(Buildins.function().toString(encPh)).append(Buildins.function().toString("、startTime：")).append(Buildins.function().toString(startTime)).append(Buildins.function().toString("、endTime：")).append(Buildins.function().toString(endTime)).append(Buildins.function().toString("，结果数据量：")).append(Buildins.function().toString(Buildins.function().length(recordList))).toString(); 

                createActionRecordCustomizeService.createActionRecord(paramBody);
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

            } else {
            } 

        } else {
        } 

        return ;
    } 

}
