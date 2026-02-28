package com.defaulttenant.soundbridges.dataservice;

import com.defaulttenant.soundbridges.context.event.file.data.IDataAwareChangeService;
import com.defaulttenant.soundbridges.web.validation.ValidationRule;
import com.defaulttenant.soundbridges.util.FileDataUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.WatchEvent;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
public class ValidationMetaDataService extends IDataAwareChangeService<Map<String, Map<String, List<ValidationRule>>>> {

    private final Logger logger = LoggerFactory.getLogger(ValidationMetaDataService.class);

    @Override
    public Map<String, Map<String, List<ValidationRule>>> loadData(String fileName, WatchEvent.Kind<?> kind) {
        logger.info("start load validation config loadData, fileName:{}",fileName);
        Map<String, Map<String, List<ValidationRule>>> validationMetaData = getValidationMetaData();
        logger.info("load validation data finished");
        return validationMetaData;
    }

    @Override
    public Path watchPath() throws IOException {
        return FileDataUtils.buildWatcherPath("validation");
    }

    private Map<String, Map<String, List<ValidationRule>>> getValidationMetaData() {
        Map<String, Map<String, List<ValidationRule>>> validationRules = FileDataUtils.readFileToCollect("validation/validationRules.json", new TypeReference<Map<String, Map<String, List<ValidationRule>>>>() {
        });
        if (validationRules == null) {
            return Collections.emptyMap();
        }
        return validationRules;
    }
}
