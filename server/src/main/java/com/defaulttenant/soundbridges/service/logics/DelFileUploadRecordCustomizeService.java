package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.defaulttenant.soundbridges.repository.DelFileUploadRecordCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.FileUploadRecordEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DelFileUploadRecordCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DelFileUploadRecordCustomizeServiceMapper delFileUploadRecordCustomizeServiceMapper;

    @Autowired
    private FileUploadRecordEntityService fileUploadRecordEntityService;

    public void delFileUploadRecord(String contentId) {
        FileUploadRecordEntity dto = new FileUploadRecordEntity();
        List<FileUploadRecordEntity> dataList = new ArrayList<>();
        if (Buildins.function().hasValue(contentId)) {
            dataList = Buildins.function().listTransform(delFileUploadRecordCustomizeServiceMapper.getAnonymousStructure_7CC303023B16FC6482D95AF40ABD7523(contentId), (item) -> item.fileUploadRecord); 
            for (Long index = 0L; index < dataList.size(); index++) {
                FileUploadRecordEntity item = dataList.get(index.intValue());
                fileUploadRecordEntityService.delete(item.id);
            } 

        } else {
        } 

        return ;
    } 

}
