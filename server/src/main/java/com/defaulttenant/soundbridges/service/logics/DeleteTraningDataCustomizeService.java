package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.DeleteTraningDataCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SoundTrainingDataEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DeleteTraningDataCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DeleteTraningDataCustomizeServiceMapper deleteTraningDataCustomizeServiceMapper;

    @Autowired
    private SoundTrainingDataEntityService soundTrainingDataEntityService;

    public String deleteTraningData() {
        List<Long> sle = new ArrayList<>();
        String result = "";
        sle = Buildins.function().listTransform(deleteTraningDataCustomizeServiceMapper.getAnonymousStructure_1C7D5328A81B04ABCEDDF2381D1B7430(), (item) -> item.soundTrainingData.id); 
        soundTrainingDataEntityService.batchDelete(sle);
        result = "删除成功！"; 
        return result;
    } 

}
