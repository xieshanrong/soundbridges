package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ActivityStatisticsEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ActicityStatisticsTypeEnum; 
import com.defaulttenant.soundbridges.javalogic.ConversionTimeService; 
import com.defaulttenant.soundbridges.javalogic.GetLastHourTimeRangeService; 
import com.defaulttenant.soundbridges.repository.CountActivityStatisticsHoursCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.ActivityStatisticsEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.LocalDate; 
import java.time.ZonedDateTime; 
import java.util.HashMap; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CountActivityStatisticsHoursCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetLastHourTimeRangeService getLastHourTimeRangeService;

    @Autowired
    private ConversionTimeService conversionTimeService;

    @Autowired
    private CountActivityStatisticsHoursCustomizeServiceMapper countActivityStatisticsHoursCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private ActivityStatisticsEntityService activityStatisticsEntityService;

    public void countActivityStatisticsHours() {
        ZonedDateTime currentDateTime = ZonedDateTime.now();
        Long activityParticipantNum = 0L;
        ZonedDateTime qryBeginDateTime = ZonedDateTime.now();
        ZonedDateTime qryEndDateTime = ZonedDateTime.now();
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
        Map<String, String> lastHourTimeRangeMap = new HashMap<>();
        ActivityStatisticsEntity ActivityStatistics = new ActivityStatisticsEntity();
        Long blessingShareUserNum = 0L;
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
        Long blessingCheckCount = 0L;
        String blessingTemplateId1 = "";
        String blessingTemplateId2 = "";
        String blessingTemplateId3 = "";
        String blessingTemplateId4 = "";
        String blessingTemplateId5 = "";
        String blessingTemplateId6 = "";
        String blessingTemplateId7 = "";
        String blessingTemplateId8 = "";
        LCAP_LOGGER.info(Buildins.function().toString("countActivityStatisticsHours：【开始】定时统计活动数据（每一小时）"));
        currentDateTime = Buildins.function().currDateTime("global"); 
        currentDate = Buildins.function().currDate("global"); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("countActivityStatisticsHours：当前日期时间currentDateTime是--")).append(Buildins.function().toString(currentDateTime)).append(Buildins.function().toString("，当前日期是--")).append(Buildins.function().toString(currentDate)).toString()));
        lastHourTimeRangeMap = getLastHourTimeRangeService.getLastHourTimeRange(currentDateTime); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("countActivityStatisticsHours：查询时间区间lastHourTimeRangeMap是--")).append(Buildins.function().toString(lastHourTimeRangeMap)).toString()));
        qryBeginDateTime = conversionTimeService.conversionTime(Buildins.function().mapGet(lastHourTimeRangeMap, "qryBeginDateTime")); 
        qryEndDateTime = conversionTimeService.conversionTime(Buildins.function().mapGet(lastHourTimeRangeMap, "qryEndDateTime")); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("countActivityStatisticsHours：查询起始时间qryBeginDateTime是--")).append(Buildins.function().toString(qryBeginDateTime)).append(Buildins.function().toString("，查询结束时间qryEndDateTime是--")).append(Buildins.function().toString(qryEndDateTime)).toString()));
        if ((Buildins.function().length(countActivityStatisticsHoursCustomizeServiceMapper.getAnonymousStructure_DB11DB070E59CA3CF50863F28883D060(qryBeginDateTime, qryEndDateTime, currentDate)).compareTo(0L) > 0)) {
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("countActivityStatisticsHours：【")).append(Buildins.function().toString(qryBeginDateTime)).append(Buildins.function().toString("--")).append(Buildins.function().toString(qryEndDateTime)).append(Buildins.function().toString("】该时间段已存在统计数据，无需重复统计入库！")).toString()));
        } else {
            activityParticipantNum = countActivityStatisticsHoursCustomizeServiceMapper.getSql1(qryBeginDateTime, qryEndDateTime); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("countActivityStatistics：参与活动用户数activityParticipantNum是--")).append(Buildins.function().toString(activityParticipantNum)).toString()));
            completedNum20 = countActivityStatisticsHoursCustomizeServiceMapper.getSql2(qryBeginDateTime, qryEndDateTime); 
            rewardsIssuedCount8 = countActivityStatisticsHoursCustomizeServiceMapper.getSql3(qryBeginDateTime, qryEndDateTime); 
            completedNum70 = countActivityStatisticsHoursCustomizeServiceMapper.getSql4(qryBeginDateTime, qryEndDateTime); 
            rewardsIssuedCount20 = countActivityStatisticsHoursCustomizeServiceMapper.getSql5(qryBeginDateTime, qryEndDateTime); 
            completedNum170 = countActivityStatisticsHoursCustomizeServiceMapper.getSql6(qryBeginDateTime, qryEndDateTime); 
            rewardsIssuedCount40 = countActivityStatisticsHoursCustomizeServiceMapper.getSql7(qryBeginDateTime, qryEndDateTime); 
            modelTrainingStartNum = countActivityStatisticsHoursCustomizeServiceMapper.getSql8(qryBeginDateTime, qryEndDateTime); 
            modelTrainingCompletedNum = countActivityStatisticsHoursCustomizeServiceMapper.getSql9(qryBeginDateTime, qryEndDateTime); 
            taskOnlockNum2 = countActivityStatisticsHoursCustomizeServiceMapper.getSql10(qryBeginDateTime, qryEndDateTime); 
            taskCompletedNum2 = countActivityStatisticsHoursCustomizeServiceMapper.getSql11(qryBeginDateTime, qryEndDateTime); 
            taskRewardIssuedCount2 = countActivityStatisticsHoursCustomizeServiceMapper.getSql12(qryBeginDateTime, qryEndDateTime); 
            blessingGenerationUserNum = countActivityStatisticsHoursCustomizeServiceMapper.getSql13(qryBeginDateTime, qryEndDateTime); 
            blessingGenerationCount = countActivityStatisticsHoursCustomizeServiceMapper.getSql14(qryBeginDateTime, qryEndDateTime); 
            blessingShareUserNum = countActivityStatisticsHoursCustomizeServiceMapper.getSql15(qryBeginDateTime, qryEndDateTime); 
            blessingShareCount = countActivityStatisticsHoursCustomizeServiceMapper.getSql16(qryBeginDateTime, qryEndDateTime); 
            blessingCheckCount = countActivityStatisticsHoursCustomizeServiceMapper.getSql17(qryBeginDateTime, qryEndDateTime); 
            inviterUserNum = countActivityStatisticsHoursCustomizeServiceMapper.getSql18(qryBeginDateTime, qryEndDateTime); 
            invitationSentCount = countActivityStatisticsHoursCustomizeServiceMapper.getSql19(qryBeginDateTime, qryEndDateTime); 
            inviterRegisteredNum = countActivityStatisticsHoursCustomizeServiceMapper.getSql20(qryBeginDateTime, qryEndDateTime); 
            inviterUnfinishedNum = countActivityStatisticsHoursCustomizeServiceMapper.getSql21(qryBeginDateTime, qryEndDateTime); 
            inviterFinishedNum = countActivityStatisticsHoursCustomizeServiceMapper.getSql22(qryBeginDateTime, qryEndDateTime); 
            inviterRewardCount10 = countActivityStatisticsHoursCustomizeServiceMapper.getSql23(qryBeginDateTime, qryEndDateTime); 
            blessingTemplateId1 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId1"); 
            blessingTemplateId2 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId2"); 
            blessingTemplateId3 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId3"); 
            blessingTemplateId4 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId4"); 
            blessingTemplateId5 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId5"); 
            blessingTemplateId6 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId6"); 
            blessingTemplateId7 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId7"); 
            blessingTemplateId8 = naslConfigurationComponent.getCustomConfig("BlessingTemplateId8"); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("countActivityStatisticsHours：blessingTemplateIds--")).append(Buildins.function().toString(blessingTemplateId1)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId2)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId3)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId4)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId5)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId6)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId7)).append(Buildins.function().toString("，")).append(Buildins.function().toString(blessingTemplateId8)).toString()));
            blessingTempGenerateCount1 = countActivityStatisticsHoursCustomizeServiceMapper.getSql24(blessingTemplateId1, qryBeginDateTime, qryEndDateTime); 
            blessingTempShareCount1 = countActivityStatisticsHoursCustomizeServiceMapper.getSql25(blessingTemplateId1, qryBeginDateTime, qryEndDateTime); 
            blessingTempGenerateCount2 = countActivityStatisticsHoursCustomizeServiceMapper.getSql26(blessingTemplateId2, qryBeginDateTime, qryEndDateTime); 
            blessingTempShareCount2 = countActivityStatisticsHoursCustomizeServiceMapper.getSql27(blessingTemplateId2, qryBeginDateTime, qryEndDateTime); 
            blessingTempGenerateCount3 = countActivityStatisticsHoursCustomizeServiceMapper.getSql28(blessingTemplateId3, qryBeginDateTime, qryEndDateTime); 
            blessingTempShareCount3 = countActivityStatisticsHoursCustomizeServiceMapper.getSql29(blessingTemplateId3, qryBeginDateTime, qryEndDateTime); 
            blessingTempGenerateCoun4 = countActivityStatisticsHoursCustomizeServiceMapper.getSql30(qryBeginDateTime, qryEndDateTime, blessingTemplateId4); 
            blessingTempShareCount4 = countActivityStatisticsHoursCustomizeServiceMapper.getSql31(qryBeginDateTime, qryEndDateTime, blessingTemplateId4); 
            blessingTempGenerateCount5 = countActivityStatisticsHoursCustomizeServiceMapper.getSql32(qryBeginDateTime, qryEndDateTime, blessingTemplateId5); 
            blessingTempShareCount5 = countActivityStatisticsHoursCustomizeServiceMapper.getSql33(qryBeginDateTime, qryEndDateTime, blessingTemplateId5); 
            blessingTempGenerateCount6 = countActivityStatisticsHoursCustomizeServiceMapper.getSql34(qryBeginDateTime, qryEndDateTime, blessingTemplateId6); 
            blessingTempShareCount6 = countActivityStatisticsHoursCustomizeServiceMapper.getSql35(qryBeginDateTime, qryEndDateTime, blessingTemplateId6); 
            blessingTempGenerateCount7 = countActivityStatisticsHoursCustomizeServiceMapper.getSql36(qryBeginDateTime, qryEndDateTime, blessingTemplateId7); 
            blessingTempShareCount7 = countActivityStatisticsHoursCustomizeServiceMapper.getSql37(qryBeginDateTime, qryEndDateTime, blessingTemplateId7); 
            blessingTempGenerateCount8 = countActivityStatisticsHoursCustomizeServiceMapper.getSql38(qryBeginDateTime, qryEndDateTime, blessingTemplateId8); 
            blessingTempShareCount8 = countActivityStatisticsHoursCustomizeServiceMapper.getSql39(qryBeginDateTime, qryEndDateTime, blessingTemplateId8); 
            ActivityStatistics.createdTime = currentDateTime; 
            ActivityStatistics.updatedTime = currentDateTime; 
            ActivityStatistics.statisticDate = currentDate; 
            ActivityStatistics.statisticsBeginTime = qryBeginDateTime; 
            ActivityStatistics.statisticsEndTime = qryEndDateTime; 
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
            ActivityStatistics.activityStatisticsType = ActicityStatisticsTypeEnum.FIELD_hour; 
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

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("countActivityStatisticsHours：统计活动数据实体ActivityStatistics是")).append(Buildins.function().toString(ActivityStatistics)).toString()));
            activityStatisticsEntityService.create(ActivityStatistics);
        } 

        LCAP_LOGGER.info(Buildins.function().toString("countActivityStatisticsHours：【结束】定时统计活动数据（每一小时）"));
        return ;
    } 

}
