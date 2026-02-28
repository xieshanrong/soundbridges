package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ActivityStatisticsEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ActicityStatisticsTypeEnum; 
import com.defaulttenant.soundbridges.repository.CountActivityStatisticsDayCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.ActivityStatisticsEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.LocalDate; 
import java.time.ZonedDateTime; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CountActivityStatisticsDayCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CountActivityStatisticsDayCustomizeServiceMapper countActivityStatisticsDayCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private ActivityStatisticsEntityService activityStatisticsEntityService;

    public void countActivityStatisticsDay() {
        ZonedDateTime currentDateTime = ZonedDateTime.now();
        Long activityParticipantNum = 0L;
        LocalDate currentDate = LocalDate.now();
        Long completedNum20 = 0L;
        Long rewardsIssuedCount8 = 0L;
        Long completedNum70 = 0L;
        Long rewardsIssuedCount20 = 0L;
        Long completedNum170 = 0L;
        Long rewardsIssuedCount40 = 0L;
        Long modelTrainingStartNum = 0L;
        Long modelTrainingCompletedNum = 0L;
        Long taskOnlockNum2 = 0L;
        Long taskCompletedNum2 = 0L;
        Long taskRewardIssuedCount2 = 0L;
        Long blessingGenerationUserNum = 0L;
        Long blessingGenerationCount = 0L;
        Long blessingShareCount = 0L;
        Long inviterUserNum = 0L;
        Long invitationSentCount = 0L;
        Long inviterRegisteredNum = 0L;
        Long inviterUnfinishedNum = 0L;
        Long inviterFinishedNum = 0L;
        Long inviterRewardCount10 = 0L;
        ActivityStatisticsEntity ActivityStatistics = new ActivityStatisticsEntity();
        Long blessingTempGenerateCount1 = 0L;
        Long blessingTempShareCount1 = 0L;
        Long blessingTempGenerateCount2 = 0L;
        Long blessingTempShareCount2 = 0L;
        Long blessingTempGenerateCount3 = 0L;
        Long blessingTempShareCount3 = 0L;
        Long blessingTempGenerateCoun4 = 0L;
        Long blessingTempShareCount4 = 0L;
        Long blessingTempGenerateCount5 = 0L;
        Long blessingTempShareCount5 = 0L;
        Long blessingTempGenerateCount6 = 0L;
        Long blessingTempShareCount6 = 0L;
        Long blessingTempGenerateCount7 = 0L;
        Long blessingTempShareCount7 = 0L;
        Long blessingTempGenerateCount8 = 0L;
        Long blessingTempShareCount8 = 0L;
        LocalDate lastDay = LocalDate.now();
        Long blessingShareUserNum = 0L;
        Long blessingCheckCount = 0L;
        String blessingTemplateId1 = "";
        String blessingTemplateId2 = "";
        String blessingTemplateId3 = "";
        String blessingTemplateId4 = "";
        String blessingTemplateId5 = "";
        String blessingTemplateId6 = "";
        String blessingTemplateId7 = "";
        String blessingTemplateId8 = "";
        LCAP_LOGGER.info(Buildins.function().toString("countActivityStatisticsDay：【开始】定时统计活动数据（每一天）"));
        currentDateTime = Buildins.function().currDateTime("global"); 
        currentDate = Buildins.function().currDate("global"); 
        lastDay = Buildins.function().alterDateTime(currentDate, "Decrease", 1L, "day"); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("countActivityStatisticsDay：当前日期时间currentDateTime是--")).append(Buildins.function().toString(currentDateTime)).append(Buildins.function().toString("，当前日期currentDate是--")).append(Buildins.function().toString(currentDate)).append(Buildins.function().toString("，昨日日期lastDay是--")).append(Buildins.function().toString(lastDay)).toString()));
        if ((Buildins.function().length(countActivityStatisticsDayCustomizeServiceMapper.getAnonymousStructure_DB11DB070E59CA3CF50863F28883D060(lastDay)).compareTo(0L) > 0)) {
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("countActivityStatisticsDay：【")).append(Buildins.function().toString(lastDay)).append(Buildins.function().toString("】该天已存在统计数据，无需重复统计入库！")).toString()));
        } else {
            activityParticipantNum = countActivityStatisticsDayCustomizeServiceMapper.getSql1(); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("countActivityStatistics：参与活动用户数activityParticipantNum是--")).append(Buildins.function().toString(activityParticipantNum)).toString()));
            completedNum20 = countActivityStatisticsDayCustomizeServiceMapper.getSql2(); 
            rewardsIssuedCount8 = countActivityStatisticsDayCustomizeServiceMapper.getSql3(); 
            completedNum70 = countActivityStatisticsDayCustomizeServiceMapper.getSql4(); 
            rewardsIssuedCount20 = countActivityStatisticsDayCustomizeServiceMapper.getSql5(); 
            completedNum170 = countActivityStatisticsDayCustomizeServiceMapper.getSql6(); 
            rewardsIssuedCount40 = countActivityStatisticsDayCustomizeServiceMapper.getSql7(); 
            modelTrainingStartNum = countActivityStatisticsDayCustomizeServiceMapper.getSql8(); 
            modelTrainingCompletedNum = countActivityStatisticsDayCustomizeServiceMapper.getSql9(); 
            taskOnlockNum2 = countActivityStatisticsDayCustomizeServiceMapper.getSql10(); 
            taskCompletedNum2 = countActivityStatisticsDayCustomizeServiceMapper.getSql11(); 
            taskRewardIssuedCount2 = countActivityStatisticsDayCustomizeServiceMapper.getSql12(); 
            blessingGenerationUserNum = countActivityStatisticsDayCustomizeServiceMapper.getSql13(); 
            blessingGenerationCount = countActivityStatisticsDayCustomizeServiceMapper.getSql14(); 
            blessingShareUserNum = countActivityStatisticsDayCustomizeServiceMapper.getSql15(); 
            blessingShareCount = countActivityStatisticsDayCustomizeServiceMapper.getSql16(); 
            blessingCheckCount = countActivityStatisticsDayCustomizeServiceMapper.getSql17(); 
            inviterUserNum = countActivityStatisticsDayCustomizeServiceMapper.getSql18(); 
            invitationSentCount = countActivityStatisticsDayCustomizeServiceMapper.getSql19(); 
            inviterRegisteredNum = countActivityStatisticsDayCustomizeServiceMapper.getSql20(); 
            inviterUnfinishedNum = countActivityStatisticsDayCustomizeServiceMapper.getSql21(); 
            inviterFinishedNum = countActivityStatisticsDayCustomizeServiceMapper.getSql22(); 
            inviterRewardCount10 = countActivityStatisticsDayCustomizeServiceMapper.getSql23(); 
            blessingTemplateId1 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId1"); 
            blessingTemplateId2 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId2"); 
            blessingTemplateId3 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId3"); 
            blessingTemplateId4 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId4"); 
            blessingTemplateId5 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId5"); 
            blessingTemplateId6 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId6"); 
            blessingTemplateId7 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId7"); 
            blessingTemplateId8 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId8"); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("countActivityStatisticsDay：blessingTemplateIds--")).append(Buildins.function().toString(blessingTemplateId1)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId2)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId3)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId4)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId5)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId6)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId7)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId8)).toString()));
            blessingTempGenerateCount1 = countActivityStatisticsDayCustomizeServiceMapper.getSql24(blessingTemplateId1); 
            blessingTempShareCount1 = countActivityStatisticsDayCustomizeServiceMapper.getSql25(blessingTemplateId1); 
            blessingTempGenerateCount2 = countActivityStatisticsDayCustomizeServiceMapper.getSql26(blessingTemplateId2); 
            blessingTempShareCount2 = countActivityStatisticsDayCustomizeServiceMapper.getSql27(blessingTemplateId2); 
            blessingTempGenerateCount3 = countActivityStatisticsDayCustomizeServiceMapper.getSql28(blessingTemplateId3); 
            blessingTempShareCount3 = countActivityStatisticsDayCustomizeServiceMapper.getSql29(blessingTemplateId3); 
            blessingTempGenerateCoun4 = countActivityStatisticsDayCustomizeServiceMapper.getSql30(blessingTemplateId4); 
            blessingTempShareCount4 = countActivityStatisticsDayCustomizeServiceMapper.getSql31(blessingTemplateId4); 
            blessingTempGenerateCount5 = countActivityStatisticsDayCustomizeServiceMapper.getSql32(blessingTemplateId5); 
            blessingTempShareCount5 = countActivityStatisticsDayCustomizeServiceMapper.getSql33(blessingTemplateId5); 
            blessingTempGenerateCount6 = countActivityStatisticsDayCustomizeServiceMapper.getSql34(blessingTemplateId6); 
            blessingTempShareCount6 = countActivityStatisticsDayCustomizeServiceMapper.getSql35(blessingTemplateId6); 
            blessingTempGenerateCount7 = countActivityStatisticsDayCustomizeServiceMapper.getSql36(blessingTemplateId7); 
            blessingTempShareCount7 = countActivityStatisticsDayCustomizeServiceMapper.getSql37(blessingTemplateId7); 
            blessingTempGenerateCount8 = countActivityStatisticsDayCustomizeServiceMapper.getSql38(blessingTemplateId8); 
            blessingTempShareCount8 = countActivityStatisticsDayCustomizeServiceMapper.getSql39(blessingTemplateId8); 
            ActivityStatistics.createdTime = currentDateTime; 
            ActivityStatistics.updatedTime = currentDateTime; 
            ActivityStatistics.statisticDate = lastDay; 
            ActivityStatistics.activityParticipantNum = activityParticipantNum; 
            ActivityStatistics.completedNum20 = completedNum20; 
            ActivityStatistics.rewardsIssuedCount8 = rewardsIssuedCount8; 
            ActivityStatistics.completedNum70 = completedNum70; 
            ActivityStatistics.rewardsIssuedCount20 = rewardsIssuedCount20; 
            ActivityStatistics.completedNum170 = completedNum170; 
            ActivityStatistics.rewardsIssuedCount40 = rewardsIssuedCount40; 
            ActivityStatistics.modelTrainingStartNum = modelTrainingStartNum; 
            ActivityStatistics.modelTrainingCompletedNum = modelTrainingCompletedNum; 
            ActivityStatistics.taskOnlockNum2 = taskOnlockNum2; 
            ActivityStatistics.taskCompletedNum2 = taskCompletedNum2; 
            ActivityStatistics.taskRewardIssuedCount2 = taskRewardIssuedCount2; 
            ActivityStatistics.blessingGenerationUserNum = blessingGenerationUserNum; 
            ActivityStatistics.blessingGenerationCount = blessingGenerationCount; 
            ActivityStatistics.blessingShareUserNum = blessingShareUserNum; 
            ActivityStatistics.blessingShareCount = blessingShareCount; 
            ActivityStatistics.inviterUserNum = inviterUserNum; 
            ActivityStatistics.invitationSentCount = invitationSentCount; 
            ActivityStatistics.inviterRegisteredNum = inviterRegisteredNum; 
            ActivityStatistics.inviterUnfinishedNum = inviterUnfinishedNum; 
            ActivityStatistics.inviterFinishedNum = inviterFinishedNum; 
            ActivityStatistics.inviterRewardCount10 = inviterFinishedNum; 
            ActivityStatistics.activityStatisticsType = ActicityStatisticsTypeEnum.FIELD_day; 
            ActivityStatistics.blessingTempGenerateCount1 = blessingTempGenerateCount1; 
            ActivityStatistics.blessingTempShareCount1 = blessingTempShareCount1; 
            ActivityStatistics.blessingTempGenerateCount2 = blessingTempGenerateCount2; 
            ActivityStatistics.blessingTempShareCount2 = blessingTempShareCount2; 
            ActivityStatistics.blessingTempGenerateCount3 = blessingTempGenerateCount3; 
            ActivityStatistics.blessingTempShareCount3 = blessingTempShareCount3; 
            ActivityStatistics.blessingTempGenerateCoun4 = blessingTempGenerateCoun4; 
            ActivityStatistics.blessingTempShareCount4 = blessingTempShareCount4; 
            ActivityStatistics.blessingTempGenerateCount5 = blessingTempGenerateCount5; 
            ActivityStatistics.blessingTempShareCount5 = blessingTempShareCount5; 
            ActivityStatistics.blessingTempGenerateCount6 = blessingTempGenerateCount6; 
            ActivityStatistics.blessingTempShareCount6 = blessingTempShareCount6; 
            ActivityStatistics.blessingTempGenerateCount7 = blessingTempGenerateCount7; 
            ActivityStatistics.blessingTempShareCount7 = blessingTempShareCount7; 
            ActivityStatistics.blessingTempGenerateCount8 = blessingTempGenerateCount8; 
            ActivityStatistics.blessingTempShareCount8 = blessingTempShareCount8; 
            ActivityStatistics.blessingCheckCount = blessingCheckCount; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("countActivityStatisticsDay：统计活动数据实体ActivityStatistics是")).append(Buildins.function().toString(ActivityStatistics)).toString()));
            activityStatisticsEntityService.create(ActivityStatistics);
        } 

        LCAP_LOGGER.info(Buildins.function().toString("countActivityStatisticsDay：【结束】定时统计活动数据（每一天）"));
        return ;
    } 

}
