package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.defaulttenant.soundbridges.service.entities.FileUploadRecordEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.math.BigDecimal; 
import java.util.HashMap; 
import java.util.LinkedHashMap; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 
import org.springframework.util.ReflectionUtils; 

@Service
public class NewFileUploadRecordCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private FileUploadRecordEntityService fileUploadRecordEntityService;

    public Map<String, Object> newFileUploadRecord(String fileContent, String contentId, String fileSize, String fileDuration) {
        if (fileSize == null) {
            fileSize = "0"; 
        } 

        if (fileDuration == null) {
            fileDuration = "0"; 
        } 

        FileUploadRecordEntity fileUploadRecord = new FileUploadRecordEntity();
        Map<String, Object> result = new HashMap<>();
        fileUploadRecord.userid = GlobalContext.getSessionVariable().currentUser.userId; 
        fileUploadRecord.fileContent = fileContent; 
        fileUploadRecord.contentId = contentId; 
        fileUploadRecord.fileSize = fileSize; 
        fileUploadRecord.fileDuration = fileDuration; 

        fileUploadRecord = fileUploadRecordEntityService.create(fileUploadRecord); 
        Buildins.function().mapPut(result, "recordId", new BigDecimal(fileUploadRecord.id));
        Buildins.function().mapPut(result, "code", new StringBuilder().append(Buildins.function().toString("1")).toString());
        Buildins.function().mapPut(result, "mag", "success");
        return result;
    } 

    public void newFileUploadRecordValidateDefaultValue(Object ext) throws Exception {
        try {
            Field fileSize = ReflectionUtils.findField(ext.getClass(), "fileSize");
            if (fileSize != null) {
                ReflectionUtils.makeAccessible(fileSize);
                if (ReflectionUtils.getField(fileSize, ext) == null) {
                    ReflectionUtils.setField(fileSize, ext, "0");
                } 

            } 

            Field fileDuration = ReflectionUtils.findField(ext.getClass(), "fileDuration");
            if (fileDuration != null) {
                ReflectionUtils.makeAccessible(fileDuration);
                if (ReflectionUtils.getField(fileDuration, ext) == null) {
                    ReflectionUtils.setField(fileDuration, ext, "0");
                } 

            } 

        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set default value error", e);
            throw e; 
        } 
    } 

    public Map<String, Object> newFileUploadRecordValidateRestDefaultValue(String fileContent, String contentId, String fileSize, String fileDuration) throws Exception {
        Map<String, Object> elements = new LinkedHashMap<>();
        try {
            elements.put("fileContent", fileContent);
            elements.put("contentId", contentId);
            if (fileSize == null) {
                fileSize = "0"; 
            } 

            elements.put("fileSize", fileSize);
            if (fileDuration == null) {
                fileDuration = "0"; 
            } 

            elements.put("fileDuration", fileDuration);
        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set rest default value error", e);
            throw e; 
        } 
        return elements;
    } 

}
