package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.javalogic.RecognitionAccuracyService; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class AccuracyCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private RecognitionAccuracyService recognitionAccuracyService;

    public String accuracy(String originalText, String recognizedText) {
        String result = "";
        result = recognitionAccuracyService.recognitionAccuracy(originalText, recognizedText); 
        return result;
    } 

}
