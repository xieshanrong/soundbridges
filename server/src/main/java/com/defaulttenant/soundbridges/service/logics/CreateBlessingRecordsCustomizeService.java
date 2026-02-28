package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.BlessingRecordsEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundActivityEntity; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.javalogic.URLEncodeUtils; 
import com.defaulttenant.soundbridges.repository.CreateBlessingRecordsCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.BlessingRecordsEntityService; 
import com.defaulttenant.soundbridges.service.entities.SoundActivityEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateBlessingRecordsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private URLEncodeUtils uRLEncodeUtils;

    @Autowired
    private CreateBlessingRecordsCustomizeServiceMapper createBlessingRecordsCustomizeServiceMapper;

    @Autowired
    private SoundActivityEntityService soundActivityEntityService;

    @Autowired
    private BlessingRecordsEntityService blessingRecordsEntityService;

    public BlessingRecordsEntity createBlessingRecords(Long templateId, String h5Url, Long activeId, String nickName, String contentId) {
        String userId = "";
        BlessingRecordsEntity addParam = new BlessingRecordsEntity();
        List<UserEnrollmentEntity> enrollmentList = new ArrayList<>();
        ZonedDateTime activeExpTime = ZonedDateTime.now();
        SoundActivityEntity activeData = new SoundActivityEntity();
        Long actId = 0L;
        String nkUrl = "";
        String densePhone = "";
        String phone = "";
        BlessingRecordsEntity result = new BlessingRecordsEntity();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        densePhone = Buildins.function().mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "DensePhone"); 
        phone = Buildins.function().mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "Phone"); 
        nkUrl = uRLEncodeUtils.encode(nickName); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用createBlessingRecords入参templateId：")).append(Buildins.function().toString(templateId)).append(Buildins.function().toString("，h5Url：")).append(Buildins.function().toString(h5Url)).append(Buildins.function().toString("，userId：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，contentId：")).append(Buildins.function().toString(contentId)).append(Buildins.function().toString(",nickName:")).append(Buildins.function().toString(nickName)).append(Buildins.function().toString("，nickNameURL:")).append(Buildins.function().toString(nkUrl)).append(Buildins.function().toString(",densePhone:")).append(Buildins.function().toString(densePhone)).append(Buildins.function().toString(",activeId：")).append(Buildins.function().toString(activeId)).append(Buildins.function().toString("，phone：")).append(Buildins.function().toString(phone)).toString()));
        enrollmentList = Buildins.function().listTransform(createBlessingRecordsCustomizeServiceMapper.getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(phone, activeId), (item) -> item.userEnrollment); 
        if (Buildins.function().hasValue(enrollmentList)) {
            actId = Buildins.function().listHead(enrollmentList).activityId; 
            activeData = soundActivityEntityService.get(actId); 
            if (Buildins.function().hasValue(activeData)) {
                activeExpTime = activeData.endTime; 
                addParam.userId = userId; 
                addParam.templateId = templateId; 
                addParam.audioId = contentId; 
                addParam.h5Url = h5Url; 
                addParam.openCount = 0L; 
                addParam.expiredTime = activeExpTime; 
                addParam.nickName = nkUrl; 
                addParam.densePhone = densePhone; 
                addParam.hasExpired = false; 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("创建模板生成记录数据addParam：")).append(Buildins.function().toString(addParam)).toString()));
                result = blessingRecordsEntityService.create(addParam); 
            } else {
            } 

        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用createBlessingRecords回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
