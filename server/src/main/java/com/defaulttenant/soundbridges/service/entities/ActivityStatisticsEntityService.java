package com.defaulttenant.soundbridges.service.entities;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.time.LocalTime;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.util.Map;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.ResponseEntity;
import org.springframework.core.io.FileUrlResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.apache.commons.lang3.StringUtils;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.beans.factory.annotation.Autowired;

import com.defaulttenant.soundbridges.context.UserContext;
import com.defaulttenant.soundbridges.domain.entities.ActivityStatisticsEntity;
import com.defaulttenant.soundbridges.domain.enumeration.*;
import com.defaulttenant.soundbridges.domain.enumeration.ActicityStatisticsTypeEnum;
import com.defaulttenant.soundbridges.domain.structure.*;
import com.defaulttenant.soundbridges.exception.ErrorManager;
import com.defaulttenant.soundbridges.exception.HttpCodeException;
import com.defaulttenant.soundbridges.repository.entities.ActivityStatisticsEntityMapper;
import com.defaulttenant.soundbridges.service.dto.filters.*;
import com.defaulttenant.soundbridges.service.dto.filters.atomic.*;
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.matching.*;
import com.defaulttenant.soundbridges.service.dto.filters.logic.unary.*;
import com.defaulttenant.soundbridges.service.entities.AbstractService;
import com.defaulttenant.soundbridges.service.entities.inner.RelationInnerService;
import com.defaulttenant.soundbridges.util.ExcelUtil;
import com.defaulttenant.soundbridges.util.SnowflakeIdWorker;
import com.netease.codewave.nasl.java.tools.Buildins;
import java.time.LocalDate;
import java.time.ZonedDateTime;
/**
* auto generate ActivityStatisticsEntityService ServiceImpl
*
* @author sys
*/
@Service
public class ActivityStatisticsEntityService extends AbstractService {
    @Autowired
    private ActivityStatisticsEntityMapper mapper;
    @Autowired
    private RelationInnerService relationInnerService;

    private Map<String, String> entityFieldNameTitleMap = new LinkedHashMap<String, String>();
    private Map<String, String> entityFieldTitleNameMap = new LinkedHashMap<String, String>();
    private Map<String, String> entityFiledColumnNameMap = new LinkedHashMap<>();

    public ActivityStatisticsEntityService() {
        entityFieldNameTitleMap.put("id", "主键");
        entityFieldTitleNameMap.put("主键", "id");
        entityFiledColumnNameMap.put("id", "id");
        entityFieldNameTitleMap.put("createdTime", "创建时间");
        entityFieldTitleNameMap.put("创建时间", "createdTime");
        entityFiledColumnNameMap.put("createdTime", "created_time");
        entityFieldNameTitleMap.put("updatedTime", "更新时间");
        entityFieldTitleNameMap.put("更新时间", "updatedTime");
        entityFiledColumnNameMap.put("updatedTime", "updated_time");
        entityFieldNameTitleMap.put("createdBy", "创建者");
        entityFieldTitleNameMap.put("创建者", "createdBy");
        entityFiledColumnNameMap.put("createdBy", "created_by");
        entityFieldNameTitleMap.put("updatedBy", "更新者");
        entityFieldTitleNameMap.put("更新者", "updatedBy");
        entityFiledColumnNameMap.put("updatedBy", "updated_by");
        entityFieldNameTitleMap.put("statisticDate", "统计日期");
        entityFieldTitleNameMap.put("统计日期", "statisticDate");
        entityFiledColumnNameMap.put("statisticDate", "statistic_date");
        entityFieldNameTitleMap.put("statisticsBeginTime", "统计数据起始时间");
        entityFieldTitleNameMap.put("统计数据起始时间", "statisticsBeginTime");
        entityFiledColumnNameMap.put("statisticsBeginTime", "statistics_begin_time");
        entityFieldNameTitleMap.put("statisticsEndTime", "统计数据结束时间");
        entityFieldTitleNameMap.put("统计数据结束时间", "statisticsEndTime");
        entityFiledColumnNameMap.put("statisticsEndTime", "statistics_end_time");
        entityFieldNameTitleMap.put("activityParticipantNum", "参与活动用户数");
        entityFieldTitleNameMap.put("参与活动用户数", "activityParticipantNum");
        entityFiledColumnNameMap.put("activityParticipantNum", "activity_participant_num");
        entityFieldNameTitleMap.put("completedNum20", "跟读20句-完成用户数");
        entityFieldTitleNameMap.put("跟读20句-完成用户数", "completedNum20");
        entityFiledColumnNameMap.put("completedNum20", "completed_num20");
        entityFieldNameTitleMap.put("rewardsIssuedCount8", "下发20句-8元奖励次数");
        entityFieldTitleNameMap.put("下发20句-8元奖励次数", "rewardsIssuedCount8");
        entityFiledColumnNameMap.put("rewardsIssuedCount8", "rewards_issued_count8");
        entityFieldNameTitleMap.put("completedNum70", "跟读70句-完成用户数");
        entityFieldTitleNameMap.put("跟读70句-完成用户数", "completedNum70");
        entityFiledColumnNameMap.put("completedNum70", "completed_num70");
        entityFieldNameTitleMap.put("rewardsIssuedCount20", "下发70句-20元奖励次数");
        entityFieldTitleNameMap.put("下发70句-20元奖励次数", "rewardsIssuedCount20");
        entityFiledColumnNameMap.put("rewardsIssuedCount20", "rewards_issued_count20");
        entityFieldNameTitleMap.put("completedNum170", "跟读170句-完成用户数");
        entityFieldTitleNameMap.put("跟读170句-完成用户数", "completedNum170");
        entityFiledColumnNameMap.put("completedNum170", "completed_num170");
        entityFieldNameTitleMap.put("rewardsIssuedCount40", "下发170句-40元奖励次数");
        entityFieldTitleNameMap.put("下发170句-40元奖励次数", "rewardsIssuedCount40");
        entityFiledColumnNameMap.put("rewardsIssuedCount40", "rewards_issued_count40");
        entityFieldNameTitleMap.put("modelTrainingStartNum", "开始训练模型人数");
        entityFieldTitleNameMap.put("开始训练模型人数", "modelTrainingStartNum");
        entityFiledColumnNameMap.put("modelTrainingStartNum", "model_training_start_num");
        entityFieldNameTitleMap.put("modelTrainingCompletedNum", "模型训练完成人数");
        entityFieldTitleNameMap.put("模型训练完成人数", "modelTrainingCompletedNum");
        entityFiledColumnNameMap.put("modelTrainingCompletedNum", "model_training_completed_num");
        entityFieldNameTitleMap.put("taskOnlockNum2", "解锁任务二用户数");
        entityFieldTitleNameMap.put("解锁任务二用户数", "taskOnlockNum2");
        entityFiledColumnNameMap.put("taskOnlockNum2", "task_onlock_num2");
        entityFieldNameTitleMap.put("taskCompletedNum2", "完成任务二用户数");
        entityFieldTitleNameMap.put("完成任务二用户数", "taskCompletedNum2");
        entityFiledColumnNameMap.put("taskCompletedNum2", "task_completed_num2");
        entityFieldNameTitleMap.put("taskRewardIssuedCount2", "下发任务二奖励金数量");
        entityFieldTitleNameMap.put("下发任务二奖励金数量", "taskRewardIssuedCount2");
        entityFiledColumnNameMap.put("taskRewardIssuedCount2", "task_reward_issued_count2");
        entityFieldNameTitleMap.put("blessingGenerationUserNum", "祝福语总生成人数");
        entityFieldTitleNameMap.put("祝福语总生成人数", "blessingGenerationUserNum");
        entityFiledColumnNameMap.put("blessingGenerationUserNum", "blessing_generation_user_num");
        entityFieldNameTitleMap.put("blessingGenerationCount", "祝福语总生成次数");
        entityFieldTitleNameMap.put("祝福语总生成次数", "blessingGenerationCount");
        entityFiledColumnNameMap.put("blessingGenerationCount", "blessing_generation_count");
        entityFieldNameTitleMap.put("blessingShareUserNum", "祝福语分享人数（去重）");
        entityFieldTitleNameMap.put("祝福语分享人数（去重）", "blessingShareUserNum");
        entityFiledColumnNameMap.put("blessingShareUserNum", "blessing_share_user_num");
        entityFieldNameTitleMap.put("blessingShareCount", "祝福语总分享次数");
        entityFieldTitleNameMap.put("祝福语总分享次数", "blessingShareCount");
        entityFiledColumnNameMap.put("blessingShareCount", "blessing_share_count");
        entityFieldNameTitleMap.put("blessingCheckCount", "祝福语-总查看次数");
        entityFieldTitleNameMap.put("祝福语-总查看次数", "blessingCheckCount");
        entityFiledColumnNameMap.put("blessingCheckCount", "blessing_check_count");
        entityFieldNameTitleMap.put("inviterUserNum", "发出邀请的用户数");
        entityFieldTitleNameMap.put("发出邀请的用户数", "inviterUserNum");
        entityFiledColumnNameMap.put("inviterUserNum", "inviter_user_num");
        entityFieldNameTitleMap.put("invitationSentCount", "用户发出邀请的次数");
        entityFieldTitleNameMap.put("用户发出邀请的次数", "invitationSentCount");
        entityFiledColumnNameMap.put("invitationSentCount", "invitation_sent_count");
        entityFieldNameTitleMap.put("inviterRegisteredNum", "通过邀请卡片进来注册成功的新用户总数");
        entityFieldTitleNameMap.put("通过邀请卡片进来注册成功的新用户总数", "inviterRegisteredNum");
        entityFiledColumnNameMap.put("inviterRegisteredNum", "inviter_registered_num");
        entityFieldNameTitleMap.put("inviterUnfinishedNum", "被邀请人处于「未完成」状态的数量");
        entityFieldTitleNameMap.put("被邀请人处于「未完成」状态的数量", "inviterUnfinishedNum");
        entityFiledColumnNameMap.put("inviterUnfinishedNum", "inviter_unfinished_num");
        entityFieldNameTitleMap.put("inviterFinishedNum", "被邀请人处于「已完成」状态的数量");
        entityFieldTitleNameMap.put("被邀请人处于「已完成」状态的数量", "inviterFinishedNum");
        entityFiledColumnNameMap.put("inviterFinishedNum", "inviter_finished_num");
        entityFieldNameTitleMap.put("inviterRewardCount10", "邀请人-10元奖励下发数量");
        entityFieldTitleNameMap.put("邀请人-10元奖励下发数量", "inviterRewardCount10");
        entityFiledColumnNameMap.put("inviterRewardCount10", "inviter_reward_count10");
        entityFieldNameTitleMap.put("activityStatisticsType", "活动统计类型");
        entityFieldTitleNameMap.put("活动统计类型", "activityStatisticsType");
        entityFiledColumnNameMap.put("activityStatisticsType", "activity_statistics_type");
        entityFieldNameTitleMap.put("blessingTempGenerateCount1", "祝福语-模版1生成次数");
        entityFieldTitleNameMap.put("祝福语-模版1生成次数", "blessingTempGenerateCount1");
        entityFiledColumnNameMap.put("blessingTempGenerateCount1", "blessing_temp_generate_count1");
        entityFieldNameTitleMap.put("blessingTempShareCount1", "祝福语-模版1分享次数");
        entityFieldTitleNameMap.put("祝福语-模版1分享次数", "blessingTempShareCount1");
        entityFiledColumnNameMap.put("blessingTempShareCount1", "blessing_temp_share_count1");
        entityFieldNameTitleMap.put("blessingTempGenerateCount2", "祝福语-模版2生成次数");
        entityFieldTitleNameMap.put("祝福语-模版2生成次数", "blessingTempGenerateCount2");
        entityFiledColumnNameMap.put("blessingTempGenerateCount2", "blessing_temp_generate_count2");
        entityFieldNameTitleMap.put("blessingTempShareCount2", "祝福语-模版2分享次数");
        entityFieldTitleNameMap.put("祝福语-模版2分享次数", "blessingTempShareCount2");
        entityFiledColumnNameMap.put("blessingTempShareCount2", "blessing_temp_share_count2");
        entityFieldNameTitleMap.put("blessingTempGenerateCount3", "祝福语-模版3生成次数");
        entityFieldTitleNameMap.put("祝福语-模版3生成次数", "blessingTempGenerateCount3");
        entityFiledColumnNameMap.put("blessingTempGenerateCount3", "blessing_temp_generate_count3");
        entityFieldNameTitleMap.put("blessingTempShareCount3", "祝福语-模版3分享次数");
        entityFieldTitleNameMap.put("祝福语-模版3分享次数", "blessingTempShareCount3");
        entityFiledColumnNameMap.put("blessingTempShareCount3", "blessing_temp_share_count3");
        entityFieldNameTitleMap.put("blessingTempGenerateCoun4", "祝福语-模版4生成次数");
        entityFieldTitleNameMap.put("祝福语-模版4生成次数", "blessingTempGenerateCoun4");
        entityFiledColumnNameMap.put("blessingTempGenerateCoun4", "blessing_temp_generate_coun4");
        entityFieldNameTitleMap.put("blessingTempShareCount4", "祝福语-模版4分享次数");
        entityFieldTitleNameMap.put("祝福语-模版4分享次数", "blessingTempShareCount4");
        entityFiledColumnNameMap.put("blessingTempShareCount4", "blessing_temp_share_count4");
        entityFieldNameTitleMap.put("blessingTempGenerateCount5", "祝福语-模版5生成次数");
        entityFieldTitleNameMap.put("祝福语-模版5生成次数", "blessingTempGenerateCount5");
        entityFiledColumnNameMap.put("blessingTempGenerateCount5", "blessing_temp_generate_count5");
        entityFieldNameTitleMap.put("blessingTempShareCount5", "祝福语-模版5分享次数");
        entityFieldTitleNameMap.put("祝福语-模版5分享次数", "blessingTempShareCount5");
        entityFiledColumnNameMap.put("blessingTempShareCount5", "blessing_temp_share_count5");
        entityFieldNameTitleMap.put("blessingTempGenerateCount6", "祝福语-模版6生成次数");
        entityFieldTitleNameMap.put("祝福语-模版6生成次数", "blessingTempGenerateCount6");
        entityFiledColumnNameMap.put("blessingTempGenerateCount6", "blessing_temp_generate_count6");
        entityFieldNameTitleMap.put("blessingTempShareCount6", "祝福语-模版6分享次数");
        entityFieldTitleNameMap.put("祝福语-模版6分享次数", "blessingTempShareCount6");
        entityFiledColumnNameMap.put("blessingTempShareCount6", "blessing_temp_share_count6");
        entityFieldNameTitleMap.put("blessingTempGenerateCount7", "祝福语-模版7生成次数");
        entityFieldTitleNameMap.put("祝福语-模版7生成次数", "blessingTempGenerateCount7");
        entityFiledColumnNameMap.put("blessingTempGenerateCount7", "blessing_temp_generate_count7");
        entityFieldNameTitleMap.put("blessingTempShareCount7", "祝福语-模版7分享次数");
        entityFieldTitleNameMap.put("祝福语-模版7分享次数", "blessingTempShareCount7");
        entityFiledColumnNameMap.put("blessingTempShareCount7", "blessing_temp_share_count7");
        entityFieldNameTitleMap.put("blessingTempGenerateCount8", "祝福语-模版8生成次数");
        entityFieldTitleNameMap.put("祝福语-模版8生成次数", "blessingTempGenerateCount8");
        entityFiledColumnNameMap.put("blessingTempGenerateCount8", "blessing_temp_generate_count8");
        entityFieldNameTitleMap.put("blessingTempShareCount8", "祝福语-模版8分享次数");
        entityFieldTitleNameMap.put("祝福语-模版8分享次数", "blessingTempShareCount8");
        entityFiledColumnNameMap.put("blessingTempShareCount8", "blessing_temp_share_count8");
    }

    /**
    * auto gen list method
    **/
    public List<ActivityStatisticsEntity> list(AbstractQueryFilter queryFilter) {
        if (null == queryFilter) {
            queryFilter = new UnaryExpressionFilter();
        }
        preHandleQueryExpression(queryFilter);
        return mapper.selectList(queryFilter);
    }

    /**
    * auto gen count method
    **/
    public long count(AbstractQueryFilter queryFilter) {
        if (null == queryFilter) {
            queryFilter = new UnaryExpressionFilter();
        }
        preHandleQueryExpression(queryFilter);
        return mapper.count(queryFilter);
    }

    /**
    * auto gen export method
    **/
    public ResponseEntity<Resource> export(AbstractQueryFilter queryFilter, String fields, HttpServletRequest request) {
        try {
            Map<String, String> exportFieldMap = entityFieldNameTitleMap;
            if (fields != null && !"".equals(fields.trim())) {
                for (String filedName : fields.split(",")) {
                    exportFieldMap = new LinkedHashMap<String, String>();
                    exportFieldMap.put(filedName, entityFieldNameTitleMap.get(filedName));
                }
            }

            List<ActivityStatisticsEntity> data = list(queryFilter);
            String storeFilePath = ExcelUtil.write(data, ActivityStatisticsEntity.class, exportFieldMap);
            Resource resource = null;
            String contentType = null;
            resource = new FileUrlResource(storeFilePath);
            contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
            if (contentType == null) {
                contentType = "application/octet-stream";
            }
            return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + ActivityStatisticsEntity.class.getSimpleName() + ".xlsx\"")
                .body(resource);
        } catch (Exception e) {
            throw new HttpCodeException(500, e);
        }
    }

        /**
         * auto gen get method
         **/
        public ActivityStatisticsEntity get( Long id ) { 
            if ( id == null ) { 
                throw new HttpCodeException(400, ErrorCodeEnum.PARAM_PRIMARY_KEY_REQUIRED.code);
            }

            ActivityStatisticsEntity entity = mapper.selectOne( id ); 

            return entity;
        }

    /**
    * auto gen create method
    **/
    @Transactional(rollbackFor = Exception.class)
    public ActivityStatisticsEntity create(ActivityStatisticsEntity entity) {
        if (null == entity) {
            throw new HttpCodeException(400, "create param is required");
        }
        // fill default value
        entity.setId(SnowflakeIdWorker.getInstance().nextId());
        entity.setCreatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
        entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
        UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
        String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
        entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
        entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
        entityValidate(entity, null);
        try {
            mapper.insert(entity);
        }catch (DuplicateKeyException e){
             throw ErrorManager.ofDatabaseDuplicateKeyError(e.getMessage());
        }
        return entity;
    }

    /**
    * auto gen batch create method
    **/
    @Transactional(rollbackFor = Exception.class)
    public List<ActivityStatisticsEntity> batchCreate(List<ActivityStatisticsEntity> entities) {
        if (null == entities || entities.isEmpty()) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_NOTHING_TODO.code);
        }

        UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
        String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();

        // fill default value
        List<ActivityStatisticsEntity> batchList = new ArrayList<>(100);
        for (ActivityStatisticsEntity entity : entities) {
            entity.setId(SnowflakeIdWorker.getInstance().nextId());
            entity.setCreatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
            entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
            entityValidate(entity, null);
            if (batchList.size() >= 100) {
                mapper.batchInsert(batchList);
                batchList.clear();
            }
            batchList.add(entity);
        }
        if (batchList.size() >= 0) {
            mapper.batchInsert(batchList);
        }
        return entities;
    }

    /**
    * auto gen update method
    **/
    @Transactional
    public ActivityStatisticsEntity update(ActivityStatisticsEntity entity, List<String> updateFields) {
        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, "ActivityStatisticsEntity");
        }
        if ( entity.getId() == null ) { 
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_PRIMARY_KEY_REQUIRED.code);
        }

        // updateFields为null时，默认全量更新
        if (null != updateFields && updateFields.size() == 1 &&  updateFields.contains("id")) {
            return entity;
        } else {
            UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
            String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
            entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
            entityValidate(entity, updateFields);
            mapper.update(entity, updateFields);

            return get(entity.getId());
        }
    }

    /**
    * auto gen batchUpdate method
    **/
    @Transactional(rollbackFor = Exception.class)
    public List<ActivityStatisticsEntity> batchUpdate(List<ActivityStatisticsEntity> entities, List<String> updateFields) {
        if (null == entities || entities.isEmpty()) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_NOTHING_TODO.code);
        }

        if (updateFields != null && updateFields.size() == 1 && updateFields.contains("id")) {
            // 进行局部更新的字段是主键，这种情况是没意义，直接返回就好
            return entities;
        }

        List<ActivityStatisticsEntity> result = new ArrayList<>(entities.size());
        UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
        String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
        List<ActivityStatisticsEntity> batchList = new ArrayList<>(100);
        List<Long> batchIdList = new ArrayList<>(100);
        for (ActivityStatisticsEntity entity : entities) {
            if (entity.getId() == null ) {
                throw new HttpCodeException(400, ErrorCodeEnum.PARAM_PRIMARY_KEY_REQUIRED.code);
            }
                entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());

            entityValidate(entity, updateFields);
            batchList.add(entity);
            batchIdList.add(entity.getId());
            if (batchList.size() >= 100) {
                mapper.batchUpdate(batchList, updateFields);
                // 查询更新后的行数据，返回数据库里最新的结果给调用方
                AbstractQueryFilter inQueryFilter = new InQueryFilter()
                    .left(new ColumnQueryFilter("ActivityStatistics", "activity_statistics", "id", "id"))
                    .right(new ListLiteralQueryFilter(batchIdList));
                result.addAll(mapper.selectList(inQueryFilter));

                batchList.clear();
                batchIdList.clear();
            }
        }

        if (batchList.size() > 0) {
            mapper.batchUpdate(batchList, updateFields);
            // 查询更新后的行数据，返回全量最新结果给调用方
            AbstractQueryFilter inQueryFilter = new InQueryFilter()
                .left(new ColumnQueryFilter("ActivityStatistics", "activity_statistics", "id", "id"))
                .right(new ListLiteralQueryFilter(batchIdList));
            result.addAll(mapper.selectList(inQueryFilter));

            batchList.clear();
            batchIdList.clear();
        }

        return result;
    }

    /**
    * auto gen delete method
    **/
    @Transactional(rollbackFor = Exception.class)
    public long delete( Long id ) { 
        if ( id == null ) { 
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_PRIMARY_KEY_REQUIRED.code);
        }
        ActivityStatisticsEntity entity = mapper.selectOne( id ); 

        if (null == entity) {
            return 0;
        }
        relationInnerService.onDelete(entity);
        return mapper.delete( id ); 
    }

    /**
    * auto gen batch delete method
    **/
    @Transactional(rollbackFor = Exception.class)
    public long batchDelete(List<Long> ids) {
        if (null == ids || ids.isEmpty()) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_NOTHING_TODO.code);
        }

        AbstractQueryFilter inQueryFilter = new InQueryFilter()
            .left(new ColumnQueryFilter("ActivityStatistics", "activity_statistics", "id", "id"))
            .right(new ListLiteralQueryFilter(ids));
        preHandleQueryExpression(inQueryFilter);
        List<ActivityStatisticsEntity>  entities = mapper.selectList(inQueryFilter);
        for (ActivityStatisticsEntity entity : entities) {
            relationInnerService.onDelete(entity);
        }

        return mapper.batchDelete(ids);
    }

    /**
    * auto gen importFile method
    **/
    @Transactional(rollbackFor = Exception.class)
    public String importFile(MultipartFile file) {
        String type;
        String[] items = file.getOriginalFilename().split("\\.");
        if (items.length > 1) {
            type = items[items.length - 1];
            if (!"xls".equalsIgnoreCase(type) && !"xlsx".equalsIgnoreCase(type)) {
                return "不支持的文件类型";
            }
        } else {
            return "不支持的文件类型";
        }

        try {
            List<ActivityStatisticsEntity> data = ExcelUtil.read(file.getInputStream(), type, ActivityStatisticsEntity.class, entityFieldTitleNameMap);
            batchCreate(data);
            return "ok";
        } catch (Exception e) {
            throw new HttpCodeException(500, e);
        }
    }
    /**
    * auto gen createOrUpdate method
    **/
    @Transactional(rollbackFor = Exception.class)
    public ActivityStatisticsEntity createOrUpdate(ActivityStatisticsEntity entity, List<String> updateFields) {
        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, ActivityStatisticsEntity.class);
        }

        if ( entity.getId() == null ) { 
            // insert
            entity = create(entity);
        }  else {
            ActivityStatisticsEntity existEntity = mapper.selectOne(entity.getId()); 
            if (null == existEntity) {
                // insert
                entity.setCreatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
                String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
                entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
                entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
                entityValidate(entity, null);
                mapper.createOrUpdate(entity);
            } else {
                // updateFields为null时，默认全量更新
                entity = update(entity, updateFields);
            }
        }
        return entity;
    }

    /**
    * auto gen updateBy method
    **/
    @Transactional(rollbackFor = Exception.class)
    public long updateBy(ActivityStatisticsEntity entity, List<String> updateFields, AbstractQueryFilter filter) {

        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, ActivityStatisticsEntity.class);
        }

        // updateFields为null时，默认全量更新
        if (null == filter) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, AbstractQueryFilter.class);
        }

        if (null != updateFields && updateFields.size() == 1 &&  updateFields.contains("id")) {
            return 0;
        } else {
            UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
            String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
            preHandleQueryExpression(filter);
            entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
            entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
            entityValidate(entity, updateFields);
            return mapper.updateBy(entity, updateFields, filter);
        }
    }

    /**
    * auto gen deleteBy method
    **/
    @Transactional(rollbackFor = Exception.class)
    public long deleteBy(AbstractQueryFilter filter) {
        if (null == filter) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, AbstractQueryFilter.class);
        }

        preHandleQueryExpression(filter);
        return mapper.deleteBy(filter);
    }

    protected void entityValidate(ActivityStatisticsEntity entity, List<String> updateFields) {
    }

    private void preHandleQueryExpression(AbstractQueryFilter filter) {
        if (filter == null) {
            return;
        }
        if (filter instanceof ColumnQueryFilter) {
            String propertyName = ((ColumnQueryFilter) filter).getProperty().getName();
            String columnName = entityFiledColumnNameMap.get(propertyName);
            columnName = null == columnName ? propertyName : columnName;
            ((ColumnQueryFilter) filter).setColumnName(columnName);
            return;
        }
        preHandleQueryExpression(filter.getLeft());
        preHandleQueryExpression(filter.getRight());
    }
}