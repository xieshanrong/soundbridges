package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ReceiveStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.FollowProgressResultsDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.FollowProgressResultsStructure; 
import com.defaulttenant.soundbridges.domain.structure.FollowProgressStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_27B3AF7A8FB30E0919AE8B6E5A95CE48; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_82F9B989CB84CA450EE8E5A01A88D66E; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7DBFAFA163BF982885CE167662EB218; 
import com.defaulttenant.soundbridges.repository.GetFollowUpProgressCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetFollowUpProgressCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetFollowUpProgressCustomizeServiceMapper getFollowUpProgressCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetDictIntegerValueCustomizeService getDictIntegerValueCustomizeService;

    public FollowProgressResultsStructure getFollowUpProgress(String userId) {
        LambdaParamWrapper<Long> countReadNum = new LambdaParamWrapper<>(0L);
        List<Long> readingMaterialCategoryIdList = new ArrayList<>();
        List<AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF> activitiesAndMaterials = new ArrayList<>();
        List<AnonymousStructure_82F9B989CB84CA450EE8E5A01A88D66E> materialsNum = new ArrayList<>();
        SoundUserSubtaskEntity shareTaskId = new SoundUserSubtaskEntity();
        Map<String, List<AnonymousStructure_27B3AF7A8FB30E0919AE8B6E5A95CE48>> soundUserSubtaskMapList = new HashMap<>();
        Long upTaskId = 0L;
        LambdaParamWrapper<String> isUnlock = new LambdaParamWrapper<>("");
        LambdaParamWrapper<Long> countNum = new LambdaParamWrapper<>(0L);
        LambdaParamWrapper<List<FollowProgressStructure>> followProgressList = new LambdaParamWrapper<>(new ArrayList<>());
        List<AnonymousStructure_27B3AF7A8FB30E0919AE8B6E5A95CE48> soundUserSubtaskList = new ArrayList<>();
        FollowProgressStructure followProgress = new FollowProgressStructure();
        List<AnonymousStructure_27B3AF7A8FB30E0919AE8B6E5A95CE48> tempObj = new ArrayList<>();
        Map<Long, Long> materialsNumMap = new HashMap<>();
        List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> UserModelSetList = new ArrayList<>();
        Long taskId = 0L;
        List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> shareTaskIdList = new ArrayList<>();
        String tempObjone = "";
        List<AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E> MaterialDetailList = new ArrayList<>();
        List<Long> rereadList = new ArrayList<>();
        Map<String, List<Long>> rereadMapList = new HashMap<>();
        Long qualifiedNum = 0L;
        String isqualified = "";
        Long sentenceNum = 0L;
        Boolean taskTwoIsUnLock = false;
        FollowProgressResultsStructure result = new FollowProgressResultsStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getFollowUpProgress---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，userId:")).append(Buildins.function().toString(userId)).toString()));
        if ((Buildins.function().equals(userId, GlobalContext.getSessionVariable().currentUser.userId))) {
        } else {
            result.code = "-1"; 
            result.msg = "非当前用户，请求异常！"; 

            return result;
        } 

        activitiesAndMaterials = getFollowUpProgressCustomizeServiceMapper.getAnonymousStructure_C28EA652552D149CCF9D0156E3E130EF(userId); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getFollowUpProgress---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，activitiesAndMaterials:")).append(Buildins.function().toString(activitiesAndMaterials)).toString()));
        if (Buildins.function().hasValue(activitiesAndMaterials)) {
        } else {
            result.code = "-2"; 
            result.msg = "查无用户可跟读材料配置！"; 

            return result;
        } 

        for (Long index = 0L; index < activitiesAndMaterials.size(); index++) {
            AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF item = activitiesAndMaterials.get(index.intValue());
            Buildins.function().add(readingMaterialCategoryIdList, item.readingMaterialCategory.id);
        } 

        materialsNum = getFollowUpProgressCustomizeServiceMapper.getSql1(readingMaterialCategoryIdList); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getFollowUpProgress---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，materialsNum:")).append(Buildins.function().toString(materialsNum)).toString()));
        for (Long index = 0L; index < materialsNum.size(); index++) {
            AnonymousStructure_82F9B989CB84CA450EE8E5A01A88D66E item = materialsNum.get(index.intValue());
            Buildins.function().mapPut(materialsNumMap, item.id, item.detail_count);
            countNum.param = (countNum.param + item.detail_count); 
        } 

        MaterialDetailList = getFollowUpProgressCustomizeServiceMapper.getSql2(GlobalContext.getSessionVariable().currentUser, readingMaterialCategoryIdList); 
        for (Long index = 0L; index < MaterialDetailList.size(); index++) {
            AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E item = MaterialDetailList.get(index.intValue());
            rereadList = Buildins.function().mapGet(rereadMapList, new StringBuilder().append(Buildins.function().toString(item.aid)).toString()); 
            if (Buildins.function().hasValue(rereadList)) {
            } else {
                rereadList = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {}); 
            } 

            if (Buildins.function().hasValue(item.cid)) {
                if ((Buildins.function().equals(item.reread, "1"))) {
                    Buildins.function().add(rereadList, item.bid);
                } else {
                } 

            } else {
                countReadNum.param = index; 
                break; 
            } 

            Buildins.function().mapPut(rereadMapList, new StringBuilder().append(Buildins.function().toString(item.aid)).toString(), rereadList);
            countReadNum.param = (countReadNum.param + 1L); 
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getFollowUpProgress---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，materialDetailList:")).append(Buildins.function().toString(MaterialDetailList)).toString()));
        upTaskId = Buildins.function().get(activitiesAndMaterials, 0L).soundMaterialConfig.taskId; 
        taskId = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("ActivityTwoTaskId"), Long.class); 
        shareTaskIdList = getFollowUpProgressCustomizeServiceMapper.getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(taskId); 
        if (Buildins.function().hasValue(shareTaskIdList)) {
            shareTaskId = Buildins.function().get(shareTaskIdList, 0L).soundUserSubtask; 
        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getFollowUpProgress---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，upTaskId:")).append(Buildins.function().toString(upTaskId)).append(Buildins.function().toString(",shareTaskId:")).append(Buildins.function().toString(shareTaskId)).toString()));
        soundUserSubtaskList = getFollowUpProgressCustomizeServiceMapper.getSql3(userId); 
        soundUserSubtaskMapList = Buildins.function().listGroupBy(soundUserSubtaskList, (item) -> item.materialConfigId); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getFollowUpProgress---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，soundUserSubtaskList：")).append(Buildins.function().toString(soundUserSubtaskList)).append(Buildins.function().toString("，soundUserSubtaskMapList:")).append(Buildins.function().toString(soundUserSubtaskMapList)).toString()));
        for (Long index = 0L; index < activitiesAndMaterials.size(); index++) {
            AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF item = activitiesAndMaterials.get(index.intValue());
            followProgress = Buildins.function().newWithInitiation(new FollowProgressStructure(), _bean1 -> {}); 
            tempObj = Buildins.function().mapGet(soundUserSubtaskMapList, new StringBuilder().append(Buildins.function().toString(item.soundMaterialConfig.id)).toString()); 
            if (Buildins.function().hasValue(tempObj)) {
                if ((Buildins.function().equals(Buildins.function().get(tempObj, 0L).receiveStatus, ReceiveStatusEnum.FIELD_2))) {
                    followProgress.isClaim = true; 
                    followProgress.isRecordReward = true; 

                } else {
                    if (Buildins.function().hasValue(Buildins.function().get(tempObj, 0L).srid)) {
                        followProgress.isClaim = false; 
                        followProgress.isRecordReward = true; 

                    } else {
                        followProgress.isClaim = false; 
                        followProgress.isRecordReward = false; 

                    } 

                } 

            } else {
                followProgress.isClaim = false; 
                followProgress.isRecordReward = false; 

            } 

            rereadList = Buildins.function().mapGet(rereadMapList, new StringBuilder().append(Buildins.function().toString(item.readingMaterialCategory.id)).toString()); 
            qualifiedNum = getDictIntegerValueCustomizeService.getDictIntegerValue(new StringBuilder().append(Buildins.function().toString(item.readingMaterialCategory.materialConfigId)).toString(), "rereadQualified", 0L); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getFollowUpProgress---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",")).append(Buildins.function().toString(item.readingMaterialCategory.id)).append(Buildins.function().toString("，")).append(Buildins.function().toString(item.readingMaterialCategory.materialConfigId)).append(Buildins.function().toString("，")).append(Buildins.function().toString(qualifiedNum)).toString()));
            if ((Buildins.function().hasValue(rereadList) && (Buildins.function().length(rereadList).compareTo(qualifiedNum) >= 0))) {
                isqualified = "0"; 
            } else {
                isqualified = "1"; 
            } 

            followProgress.amount = item.soundMaterialConfig.displayAmount; 
            followProgress.sentenceNum = Buildins.function().mapGet(materialsNumMap, item.readingMaterialCategory.id); 
            followProgress.taskId = item.soundMaterialConfig.taskId; 
            followProgress.materialConfigId = item.readingMaterialCategory.materialConfigId; 
            followProgress.readingMaterialCategoryId = item.readingMaterialCategory.id; 
            followProgress.rereadList = Buildins.function().mapGet(rereadMapList, new StringBuilder().append(Buildins.function().toString(item.readingMaterialCategory.id)).toString()); 
            followProgress.isQualified = isqualified; 

            Buildins.function().add(followProgressList.param, Buildins.function().clone(followProgress));
        } 

        isUnlock.param = "0"; 
        UserModelSetList = getFollowUpProgressCustomizeServiceMapper.getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(GlobalContext.getSessionVariable().currentUser); 
        if (Buildins.function().hasValue(UserModelSetList)) {
            if ((Buildins.function().notEquals(Buildins.function().get(UserModelSetList, 0L).userModelSet.modelId, null))) {
                isUnlock.param = "2"; 
            } else {
                isUnlock.param = "1"; 
            } 

        } else {
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getFollowUpProgress---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，taskTwoId：")).append(Buildins.function().toString(taskId)).toString()));
            if ((Buildins.function().length(getFollowUpProgressCustomizeServiceMapper.getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F41(userId, taskId)).compareTo(0L) > 0)) {
                isUnlock.param = "2"; 
            } else {
            } 

        } 

        if ((countNum.param.compareTo(0L) <= 0)) {
            countNum.param = 170L; 
        } else {
        } 

        result.code = "1"; 
        result.msg = "成功"; 
        result.followProgressResultsData = Buildins.function().newWithInitiation(new FollowProgressResultsDataStructure(), _bean1 -> {
    _bean1.followProgressList = followProgressList.param; 
    _bean1.startQuantity = 0L; 
    _bean1.endQuantity = countNum.param; 
    _bean1.isUnlock = isUnlock.param; 
    _bean1.readNum = countReadNum.param; 
} ); 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getFollowUpProgress---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result:")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
