package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ActionRecordTypeEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.ActionRecordParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.DowloadResultStructure; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.DownAllCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.FileUploadRecordEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DownAllCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private DownAllCustomizeServiceMapper downAllCustomizeServiceMapper;

    @Autowired
    private CreateActionRecordCustomizeService createActionRecordCustomizeService;

    @Autowired
    private NewDownloadUrlCustomizeService newDownloadUrlCustomizeService;

    @Autowired
    private FileUploadRecordEntityService fileUploadRecordEntityService;

    public DowloadResultStructure downAll(String phone, ZonedDateTime startTime, ZonedDateTime endTime) {
        List<CloudDiskRecordEntity> dataList = new ArrayList<>();
        CloudDiskRecordEntity head = new CloudDiskRecordEntity();
        DowloadResultStructure rsp = new DowloadResultStructure();
        String encPh = "";
        List<FileUploadRecordEntity> recordList = new ArrayList<>();
        ActionRecordParamStructure paramBody = new ActionRecordParamStructure();
        DowloadResultStructure result = new DowloadResultStructure();
        encPh = aesEncService.aesEnc(phone); 
        dataList = Buildins.function().listTransform(downAllCustomizeServiceMapper.getAnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306(encPh), (item) -> item.cloudDiskRecord); 
        if ((Buildins.function().length(dataList).compareTo(0L) > 0)) {
            head = Buildins.function().listHead(dataList); 
            if (Buildins.function().hasValue(head.token)) {
                recordList = Buildins.function().listTransform(downAllCustomizeServiceMapper.getAnonymousStructure_7CC303023B16FC6482D95AF40ABD7523(head, startTime, endTime), (item) -> item.fileUploadRecord); 
                paramBody.type = ActionRecordTypeEnumEnum.FIELD_8; 
                paramBody.userId = GlobalContext.getSessionVariable().currentUser.userId; 
                paramBody.logContent = new StringBuilder().append(Buildins.function().toString("入参：encPh：")).append(Buildins.function().toString(encPh)).append(Buildins.function().toString("、startTime：")).append(Buildins.function().toString(startTime)).append(Buildins.function().toString("、endTime：")).append(Buildins.function().toString(endTime)).append(Buildins.function().toString("，结果数据量：")).append(Buildins.function().toString(Buildins.function().length(recordList))).toString(); 

                createActionRecordCustomizeService.createActionRecord(paramBody);
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("查询出来要下载的内容：")).append(Buildins.function().toString(recordList)).toString()));
                for (Long index = 0L; index < recordList.size(); index++) {
                    FileUploadRecordEntity item = recordList.get(index.intValue());
                    rsp = newDownloadUrlCustomizeService.newDownloadUrl(item.contentId, phone, head.userId, head.token); 
                    if (Buildins.function().hasValue(rsp.result.url)) {
                        item.fileUrl = rsp.result.url; 
                        fileUploadRecordEntityService.update(item, Arrays.asList("id", "fileUrl", "updatedTime"));
                    } else {
                    } 

                } 

                result = rsp; 
            } else {
            } 

        } else {
        } 

        return result;
    } 

}
