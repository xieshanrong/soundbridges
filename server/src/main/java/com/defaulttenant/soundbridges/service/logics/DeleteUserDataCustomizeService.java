package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter.Property; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.IdentifierQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.compare.EqualQueryFilter; 
import com.defaulttenant.soundbridges.service.entities.CatalogRecordsEntityService; 
import com.defaulttenant.soundbridges.service.entities.CloudDiskRecordEntityService; 
import com.defaulttenant.soundbridges.service.entities.FaceToFaceSessionEntityService; 
import com.defaulttenant.soundbridges.service.entities.FileUploadRecordEntityService; 
import com.defaulttenant.soundbridges.service.entities.GuaranteedDeliveryMsgSettingEntityService; 
import com.defaulttenant.soundbridges.service.entities.MaterialRecordFrequencyEntityService; 
import com.defaulttenant.soundbridges.service.entities.NovelChapterReadEntityService; 
import com.defaulttenant.soundbridges.service.entities.QuickCateEntityService; 
import com.defaulttenant.soundbridges.service.entities.Self_directedPracticeRecordEntityService; 
import com.defaulttenant.soundbridges.service.entities.SessionContentAIEntityService; 
import com.defaulttenant.soundbridges.service.entities.SessionContentEntityService; 
import com.defaulttenant.soundbridges.service.entities.SingleSessionMappingEntityService; 
import com.defaulttenant.soundbridges.service.entities.UserModelSetEntityService; 
import com.defaulttenant.soundbridges.service.entities.UserSettingEntityService; 
import com.defaulttenant.soundbridges.service.entities.UserWaringEntityService; 
import com.defaulttenant.soundbridges.service.entities.VideoBusinessCardsSettingEntityService; 
import com.defaulttenant.soundbridges.service.entities.VideoWarringTipEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DeleteUserDataCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private FaceToFaceSessionEntityService faceToFaceSessionEntityService;

    @Autowired
    private SessionContentEntityService sessionContentEntityService;

    @Autowired
    private UserSettingEntityService userSettingEntityService;

    @Autowired
    private QuickCateEntityService quickCateEntityService;

    @Autowired
    private CatalogRecordsEntityService catalogRecordsEntityService;

    @Autowired
    private NovelChapterReadEntityService novelChapterReadEntityService;

    @Autowired
    private UserModelSetEntityService userModelSetEntityService;

    @Autowired
    private MaterialRecordFrequencyEntityService materialRecordFrequencyEntityService;

    @Autowired
    private CloudDiskRecordEntityService cloudDiskRecordEntityService;

    @Autowired
    private VideoWarringTipEntityService videoWarringTipEntityService;

    @Autowired
    private Self_directedPracticeRecordEntityService self_directedPracticeRecordEntityService;

    @Autowired
    private FileUploadRecordEntityService fileUploadRecordEntityService;

    @Autowired
    private SessionContentAIEntityService sessionContentAIEntityService;

    @Autowired
    private VideoBusinessCardsSettingEntityService videoBusinessCardsSettingEntityService;

    @Autowired
    private GuaranteedDeliveryMsgSettingEntityService guaranteedDeliveryMsgSettingEntityService;

    @Autowired
    private SingleSessionMappingEntityService singleSessionMappingEntityService;

    @Autowired
    private UserWaringEntityService userWaringEntityService;

    public void deleteUserData() {
        String userId = "";
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        faceToFaceSessionEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        sessionContentEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        userSettingEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        quickCateEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "createUId", "createUId", new ColumnQueryFilter.Property("", "createUId"))).right(new IdentifierQueryFilter("userId", userId)));
        quickCateEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "createUId", "createUId", new ColumnQueryFilter.Property("", "createUId"))).right(new IdentifierQueryFilter("userId", userId)));
        catalogRecordsEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        novelChapterReadEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        userModelSetEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        materialRecordFrequencyEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        cloudDiskRecordEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        videoWarringTipEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        self_directedPracticeRecordEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        fileUploadRecordEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userid", "userid", new ColumnQueryFilter.Property("", "userid"))).right(new IdentifierQueryFilter("userId", userId)));
        sessionContentAIEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        videoBusinessCardsSettingEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        guaranteedDeliveryMsgSettingEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        singleSessionMappingEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        userWaringEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        return ;
    } 

}
