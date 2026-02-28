package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CollectionProgressEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.CollectionProgressStatusEnum; 
import com.defaulttenant.soundbridges.service.entities.CollectionProgressEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateCollectionProgressCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CollectionProgressEntityService collectionProgressEntityService;

    public CollectionProgressEntity createCollectionProgress(CollectionProgressStatusEnum CollectionProgressStatus) {
        LambdaParamWrapper<CollectionProgressStatusEnum> CollectionProgressStatusWrapper = new LambdaParamWrapper<>(CollectionProgressStatus);
        CollectionProgressEntity result = new CollectionProgressEntity();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("currentUser:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser)).toString()));
        result = collectionProgressEntityService.create(Buildins.function().newWithInitiation(new CollectionProgressEntity(), _bean1 -> {
    _bean1.curProgress = 200L; 
    _bean1.status = CollectionProgressStatusWrapper.param; 
    _bean1.userid = GlobalContext.getSessionVariable().currentUser.userId; 
} )); 
        return result;
    } 

}
