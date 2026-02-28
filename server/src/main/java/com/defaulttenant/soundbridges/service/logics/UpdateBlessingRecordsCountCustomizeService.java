package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.BlessingRecordsEntity; 
import com.defaulttenant.soundbridges.domain.entities.BlessingShardRecordsEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ShareStatusEnum; 
import com.defaulttenant.soundbridges.service.entities.BlessingRecordsEntityService; 
import com.defaulttenant.soundbridges.service.entities.BlessingShardRecordsEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.Arrays; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UpdateBlessingRecordsCountCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private BlessingRecordsEntityService blessingRecordsEntityService;

    @Autowired
    private BlessingShardRecordsEntityService blessingShardRecordsEntityService;

    public void updateBlessingRecordsCount(Long blessingRecordId, Long taskId, String type) {
        BlessingRecordsEntity BlessingRecord = new BlessingRecordsEntity();
        Long count = 0L;
        BlessingShardRecordsEntity blessingShardRecord = new BlessingShardRecordsEntity();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用updateBlessingRecordsCount入参blessingRecordId：")).append(Buildins.function().toString(blessingRecordId)).append(Buildins.function().toString(",taskId：")).append(Buildins.function().toString(taskId)).append(Buildins.function().toString("，type：")).append(Buildins.function().toString(type)).toString()));
        BlessingRecord = blessingRecordsEntityService.get(blessingRecordId); 
        if (Buildins.function().hasValue(BlessingRecord.id)) {
            if ((Buildins.function().equals(type, "1"))) {
                if ((Buildins.function().equals(BlessingRecord.hasShared, ShareStatusEnum.FIELD_0))) {
                    BlessingRecord.hasShared = ShareStatusEnum.FIELD_1; 
                } else {
                } 

                blessingShardRecord.userId = BlessingRecord.userId; 
                blessingShardRecord.templateId = BlessingRecord.templateId; 

                blessingShardRecordsEntityService.create(blessingShardRecord);
            } else {
                if ((BlessingRecord.openCount.compareTo(99L) >= 0)) {
                    BlessingRecord.hasExpired = true; 
                } else {
                } 

                count = (BlessingRecord.openCount + 1L); 
                BlessingRecord.openCount = count; 
            } 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用记录表更新接口入参：")).append(Buildins.function().toString(BlessingRecord)).toString()));
            blessingRecordsEntityService.update(BlessingRecord, Arrays.asList("id", "updatedTime", "hasShared", "openCount", "hasExpired"));
        } else {
        } 

        return ;
    } 

}
