package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskDetailConfigEntity; 
import com.defaulttenant.soundbridges.repository.DelActivityConfigurationCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SoundActivityEntityService; 
import com.defaulttenant.soundbridges.service.entities.SoundTaskConfigEntityService; 
import com.defaulttenant.soundbridges.service.entities.SoundTaskDetailConfigEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DelActivityConfigurationCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SoundActivityEntityService soundActivityEntityService;

    @Autowired
    private DelActivityConfigurationCustomizeServiceMapper delActivityConfigurationCustomizeServiceMapper;

    @Autowired
    private SoundTaskDetailConfigEntityService soundTaskDetailConfigEntityService;

    @Autowired
    private SoundTaskConfigEntityService soundTaskConfigEntityService;

    public void delActivityConfiguration(Long activityId) {
        List<SoundTaskConfigEntity> list = new ArrayList<>();
        List<Long> taskIdList = new ArrayList<>();
        List<SoundTaskDetailConfigEntity> detailsList = new ArrayList<>();
        List<Long> deatilsIdList = new ArrayList<>();
        soundActivityEntityService.delete(activityId);
        list = Buildins.function().listTransform(delActivityConfigurationCustomizeServiceMapper.getAnonymousStructure_09225BA22E511F711273769FF96852D8(activityId), (item) -> item.soundTaskConfig); 
        taskIdList = Buildins.function().listTransform(list, (item) -> item.id); 
        if ((Buildins.function().length(taskIdList).compareTo(0L) > 0)) {
            detailsList = Buildins.function().listTransform(delActivityConfigurationCustomizeServiceMapper.getAnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991(taskIdList), (item) -> item.soundTaskDetailConfig); 
            if ((Buildins.function().length(detailsList).compareTo(0L) > 0)) {
                deatilsIdList = Buildins.function().listTransform(detailsList, (item) -> item.id); 
                soundTaskDetailConfigEntityService.batchDelete(deatilsIdList);
            } else {
            } 

            soundTaskConfigEntityService.batchDelete(taskIdList);
        } else {
        } 

        return ;
    } 

}
