package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CollectionProgressEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.CollectionProgressStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE; 
import com.defaulttenant.soundbridges.service.entities.CollectionProgressEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UpdateCollectionProgressCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCollectionProgress1CustomizeService getCollectionProgress1CustomizeService;

    @Autowired
    private CollectionProgressEntityService collectionProgressEntityService;

    public void updateCollectionProgress(String userid, Long trainingDataVolume) {
        CollectionProgressEntity CollectionProgress = new CollectionProgressEntity();
        List<AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE> variable1 = new ArrayList<>();
        variable1 = getCollectionProgress1CustomizeService.getCollectionProgress1(userid); 
        if (Buildins.function().hasValue(variable1)) {
            CollectionProgress = Buildins.function().listHead(variable1).collectionProgress; 
            if ((Buildins.function().equals(trainingDataVolume, 200L))) {
                CollectionProgress.curProgress = 600L; 
                CollectionProgress.status = CollectionProgressStatusEnum.FIELD_0; 

            } else if ((Buildins.function().equals(trainingDataVolume, 600L))) {
                CollectionProgress.curProgress = 1000L; 
                CollectionProgress.status = CollectionProgressStatusEnum.FIELD_0; 

            } else if ((Buildins.function().equals(trainingDataVolume, 1000L))) {
                CollectionProgress.curProgress = 1000L; 
                CollectionProgress.status = CollectionProgressStatusEnum.FIELD_2; 

            } 

            collectionProgressEntityService.update(CollectionProgress, null);
        } else {
        } 

        return ;
    } 

}
