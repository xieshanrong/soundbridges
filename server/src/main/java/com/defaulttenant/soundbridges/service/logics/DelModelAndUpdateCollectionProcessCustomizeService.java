package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CollectionProgressEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.CollectionProgressStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7DBFAFA163BF982885CE167662EB218; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE; 
import com.defaulttenant.soundbridges.repository.DelModelAndUpdateCollectionProcessCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.CollectionProgressEntityService; 
import com.defaulttenant.soundbridges.service.entities.UserModelSetEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DelModelAndUpdateCollectionProcessCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DelModelAndUpdateCollectionProcessCustomizeServiceMapper delModelAndUpdateCollectionProcessCustomizeServiceMapper;

    @Autowired
    private DeleteUserModelByUserIdCustomizeService deleteUserModelByUserIdCustomizeService;

    @Autowired
    private UserModelSetEntityService userModelSetEntityService;

    @Autowired
    private GetCollectionProgress1CustomizeService getCollectionProgress1CustomizeService;

    @Autowired
    private CollectionProgressEntityService collectionProgressEntityService;

    public void delModelAndUpdateCollectionProcess(String userid, String taskid) {
        List<Long> userModelSetList = new ArrayList<>();
        List<AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE> CollectionProgressList = new ArrayList<>();
        CollectionProgressEntity CollectionProgress = new CollectionProgressEntity();
        List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> userModelList = new ArrayList<>();
        userModelList = delModelAndUpdateCollectionProcessCustomizeServiceMapper.getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(userid, taskid); 
        for (Long index = 0L; index < userModelList.size(); index++) {
            AnonymousStructure_C7DBFAFA163BF982885CE167662EB218 item = userModelList.get(index.intValue());
            deleteUserModelByUserIdCustomizeService.deleteUserModelByUserId(item.userModelSet.modelId);
        } 

        userModelSetList = Buildins.function().listTransform(userModelList, (item) -> item.userModelSet.id); 
        if (Buildins.function().hasValue(userModelSetList)) {
            userModelSetEntityService.batchDelete(userModelSetList);
        } else {
        } 

        CollectionProgressList = getCollectionProgress1CustomizeService.getCollectionProgress1(userid); 
        if (Buildins.function().hasValue(CollectionProgressList)) {
            CollectionProgress = Buildins.function().listHead(CollectionProgressList).collectionProgress; 
            CollectionProgress.status = CollectionProgressStatusEnum.FIELD_1; 
            collectionProgressEntityService.update(CollectionProgress, null);
        } else {
        } 

        return ;
    } 

}
