package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.defaulttenant.soundbridges.service.entities.FileUploadRecordEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class FileUploadRecordCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private FileUploadRecordEntityService fileUploadRecordEntityService;

    public void fileUploadRecord(String fileUrl, String fileContent) {
        FileUploadRecordEntity fileUploadRecord = new FileUploadRecordEntity();
        fileUploadRecord.fileUrl = fileUrl; 
        fileUploadRecord.fileContent = fileContent; 
        fileUploadRecord.userid = GlobalContext.getSessionVariable().currentUser.userId; 

        fileUploadRecordEntityService.create(fileUploadRecord);
        return ;
    } 

}
