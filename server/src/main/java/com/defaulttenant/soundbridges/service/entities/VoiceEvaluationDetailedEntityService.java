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
import com.defaulttenant.soundbridges.domain.entities.VoiceEvaluationDetailedEntity;
import com.defaulttenant.soundbridges.domain.enumeration.*;
import com.defaulttenant.soundbridges.domain.structure.*;
import com.defaulttenant.soundbridges.exception.ErrorManager;
import com.defaulttenant.soundbridges.exception.HttpCodeException;
import com.defaulttenant.soundbridges.repository.entities.VoiceEvaluationDetailedEntityMapper;
import com.defaulttenant.soundbridges.service.dto.filters.*;
import com.defaulttenant.soundbridges.service.dto.filters.atomic.*;
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.matching.*;
import com.defaulttenant.soundbridges.service.dto.filters.logic.unary.*;
import com.defaulttenant.soundbridges.service.entities.AbstractService;
import com.defaulttenant.soundbridges.service.entities.inner.RelationInnerService;
import com.defaulttenant.soundbridges.util.ExcelUtil;
import com.defaulttenant.soundbridges.util.SnowflakeIdWorker;
import com.netease.codewave.nasl.java.tools.Buildins;
import java.math.BigDecimal;
import java.time.ZonedDateTime;
/**
* auto generate VoiceEvaluationDetailedEntityService ServiceImpl
*
* @author sys
*/
@Service
public class VoiceEvaluationDetailedEntityService extends AbstractService {
    @Autowired
    private VoiceEvaluationDetailedEntityMapper mapper;
    @Autowired
    private RelationInnerService relationInnerService;

    private Map<String, String> entityFieldNameTitleMap = new LinkedHashMap<String, String>();
    private Map<String, String> entityFieldTitleNameMap = new LinkedHashMap<String, String>();
    private Map<String, String> entityFiledColumnNameMap = new LinkedHashMap<>();

    public VoiceEvaluationDetailedEntityService() {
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
        entityFieldNameTitleMap.put("pychar", "目标汉字。");
        entityFieldTitleNameMap.put("目标汉字。", "pychar");
        entityFiledColumnNameMap.put("pychar", "pychar");
        entityFieldNameTitleMap.put("targetInitial", "目标声母。");
        entityFieldTitleNameMap.put("目标声母。", "targetInitial");
        entityFiledColumnNameMap.put("targetInitial", "target_initial");
        entityFieldNameTitleMap.put("targetInitialScore", "目标声母的置信度得分。");
        entityFieldTitleNameMap.put("目标声母的置信度得分。", "targetInitialScore");
        entityFiledColumnNameMap.put("targetInitialScore", "target_initial_score");
        entityFieldNameTitleMap.put("targetFinal", "目标韵母。");
        entityFieldTitleNameMap.put("目标韵母。", "targetFinal");
        entityFiledColumnNameMap.put("targetFinal", "target_final");
        entityFieldNameTitleMap.put("targetFinalScore", "目标韵母的置信度得分。");
        entityFieldTitleNameMap.put("目标韵母的置信度得分。", "targetFinalScore");
        entityFiledColumnNameMap.put("targetFinalScore", "target_final_score");
        entityFieldNameTitleMap.put("targetTone", "目标声调（数字 1-5）。");
        entityFieldTitleNameMap.put("目标声调（数字 1-5）。", "targetTone");
        entityFiledColumnNameMap.put("targetTone", "target_tone");
        entityFieldNameTitleMap.put("targetToneScore", "目标声调的置信度得分。");
        entityFieldTitleNameMap.put("目标声调的置信度得分。", "targetToneScore");
        entityFiledColumnNameMap.put("targetToneScore", "target_tone_score");
        entityFieldNameTitleMap.put("predictedInitial", "实际发音识别出的声母。");
        entityFieldTitleNameMap.put("实际发音识别出的声母。", "predictedInitial");
        entityFiledColumnNameMap.put("predictedInitial", "predicted_initial");
        entityFieldNameTitleMap.put("predictedInitialScore", "预测声母的置信度得分。");
        entityFieldTitleNameMap.put("预测声母的置信度得分。", "predictedInitialScore");
        entityFiledColumnNameMap.put("predictedInitialScore", "predicted_initial_score");
        entityFieldNameTitleMap.put("predictedFinal", "实际发音识别出的韵母。");
        entityFieldTitleNameMap.put("实际发音识别出的韵母。", "predictedFinal");
        entityFiledColumnNameMap.put("predictedFinal", "predicted_final");
        entityFieldNameTitleMap.put("predictedFinalScore", "	预测韵母的置信度得分。");
        entityFieldTitleNameMap.put("	预测韵母的置信度得分。", "predictedFinalScore");
        entityFiledColumnNameMap.put("predictedFinalScore", "predicted_final_score");
        entityFieldNameTitleMap.put("predictedTone", "实际发音识别出的声调。");
        entityFieldTitleNameMap.put("实际发音识别出的声调。", "predictedTone");
        entityFiledColumnNameMap.put("predictedTone", "predicted_tone");
        entityFieldNameTitleMap.put("predictedToneScore", "预测声调的置信度得分。");
        entityFieldTitleNameMap.put("预测声调的置信度得分。", "predictedToneScore");
        entityFiledColumnNameMap.put("predictedToneScore", "predicted_tone_score");
        entityFieldNameTitleMap.put("initialScore", "声母综合得分（0.0 - 1.0）。");
        entityFieldTitleNameMap.put("声母综合得分（0.0 - 1.0）。", "initialScore");
        entityFiledColumnNameMap.put("initialScore", "initial_score");
        entityFieldNameTitleMap.put("finalScore", "韵母综合得分（0.0 - 1.0）。");
        entityFieldTitleNameMap.put("韵母综合得分（0.0 - 1.0）。", "finalScore");
        entityFiledColumnNameMap.put("finalScore", "final_score");
        entityFieldNameTitleMap.put("toneScore", "声调综合得分（0.0 - 1.0）。");
        entityFieldTitleNameMap.put("声调综合得分（0.0 - 1.0）。", "toneScore");
        entityFiledColumnNameMap.put("toneScore", "tone_score");
        entityFieldNameTitleMap.put("overallScore", "整体综合得分（0.0 - 1.0）。");
        entityFieldTitleNameMap.put("整体综合得分（0.0 - 1.0）。", "overallScore");
        entityFiledColumnNameMap.put("overallScore", "overall_score");
        entityFieldNameTitleMap.put("readRecordId", "材料记录id");
        entityFieldTitleNameMap.put("材料记录id", "readRecordId");
        entityFiledColumnNameMap.put("readRecordId", "read_record_id");
        entityFieldNameTitleMap.put("userId", "用户id");
        entityFieldTitleNameMap.put("用户id", "userId");
        entityFiledColumnNameMap.put("userId", "user_id");
    }

    /**
    * auto gen list method
    **/
    public List<VoiceEvaluationDetailedEntity> list(AbstractQueryFilter queryFilter) {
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

            List<VoiceEvaluationDetailedEntity> data = list(queryFilter);
            String storeFilePath = ExcelUtil.write(data, VoiceEvaluationDetailedEntity.class, exportFieldMap);
            Resource resource = null;
            String contentType = null;
            resource = new FileUrlResource(storeFilePath);
            contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
            if (contentType == null) {
                contentType = "application/octet-stream";
            }
            return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + VoiceEvaluationDetailedEntity.class.getSimpleName() + ".xlsx\"")
                .body(resource);
        } catch (Exception e) {
            throw new HttpCodeException(500, e);
        }
    }

        /**
         * auto gen get method
         **/
        public VoiceEvaluationDetailedEntity get( Long id ) { 
            if ( id == null ) { 
                throw new HttpCodeException(400, ErrorCodeEnum.PARAM_PRIMARY_KEY_REQUIRED.code);
            }

            VoiceEvaluationDetailedEntity entity = mapper.selectOne( id ); 

            return entity;
        }

    /**
    * auto gen create method
    **/
    @Transactional(rollbackFor = Exception.class)
    public VoiceEvaluationDetailedEntity create(VoiceEvaluationDetailedEntity entity) {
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
        entity.setTargetInitialScore(null != entity.getTargetInitialScore() ? entity.getTargetInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
        entity.setTargetFinalScore(null != entity.getTargetFinalScore() ? entity.getTargetFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
        entity.setTargetToneScore(null != entity.getTargetToneScore() ? entity.getTargetToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
        entity.setPredictedInitialScore(null != entity.getPredictedInitialScore() ? entity.getPredictedInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
        entity.setPredictedFinalScore(null != entity.getPredictedFinalScore() ? entity.getPredictedFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
        entity.setPredictedToneScore(null != entity.getPredictedToneScore() ? entity.getPredictedToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
        entity.setInitialScore(null != entity.getInitialScore() ? entity.getInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
        entity.setFinalScore(null != entity.getFinalScore() ? entity.getFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
        entity.setToneScore(null != entity.getToneScore() ? entity.getToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
        entity.setOverallScore(null != entity.getOverallScore() ? entity.getOverallScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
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
    public List<VoiceEvaluationDetailedEntity> batchCreate(List<VoiceEvaluationDetailedEntity> entities) {
        if (null == entities || entities.isEmpty()) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_NOTHING_TODO.code);
        }

        UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
        String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();

        // fill default value
        List<VoiceEvaluationDetailedEntity> batchList = new ArrayList<>(100);
        for (VoiceEvaluationDetailedEntity entity : entities) {
            entity.setId(SnowflakeIdWorker.getInstance().nextId());
            entity.setCreatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
            entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
            entity.setTargetInitialScore(null != entity.getTargetInitialScore() ? entity.getTargetInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setTargetFinalScore(null != entity.getTargetFinalScore() ? entity.getTargetFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setTargetToneScore(null != entity.getTargetToneScore() ? entity.getTargetToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setPredictedInitialScore(null != entity.getPredictedInitialScore() ? entity.getPredictedInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setPredictedFinalScore(null != entity.getPredictedFinalScore() ? entity.getPredictedFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setPredictedToneScore(null != entity.getPredictedToneScore() ? entity.getPredictedToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setInitialScore(null != entity.getInitialScore() ? entity.getInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setFinalScore(null != entity.getFinalScore() ? entity.getFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setToneScore(null != entity.getToneScore() ? entity.getToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setOverallScore(null != entity.getOverallScore() ? entity.getOverallScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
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
    public VoiceEvaluationDetailedEntity update(VoiceEvaluationDetailedEntity entity, List<String> updateFields) {
        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, "VoiceEvaluationDetailedEntity");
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
            entity.setTargetInitialScore(null != entity.getTargetInitialScore() ? entity.getTargetInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setTargetFinalScore(null != entity.getTargetFinalScore() ? entity.getTargetFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setTargetToneScore(null != entity.getTargetToneScore() ? entity.getTargetToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setPredictedInitialScore(null != entity.getPredictedInitialScore() ? entity.getPredictedInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setPredictedFinalScore(null != entity.getPredictedFinalScore() ? entity.getPredictedFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setPredictedToneScore(null != entity.getPredictedToneScore() ? entity.getPredictedToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setInitialScore(null != entity.getInitialScore() ? entity.getInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setFinalScore(null != entity.getFinalScore() ? entity.getFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setToneScore(null != entity.getToneScore() ? entity.getToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setOverallScore(null != entity.getOverallScore() ? entity.getOverallScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entityValidate(entity, updateFields);
            mapper.update(entity, updateFields);

            return get(entity.getId());
        }
    }

    /**
    * auto gen batchUpdate method
    **/
    @Transactional(rollbackFor = Exception.class)
    public List<VoiceEvaluationDetailedEntity> batchUpdate(List<VoiceEvaluationDetailedEntity> entities, List<String> updateFields) {
        if (null == entities || entities.isEmpty()) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_NOTHING_TODO.code);
        }

        if (updateFields != null && updateFields.size() == 1 && updateFields.contains("id")) {
            // 进行局部更新的字段是主键，这种情况是没意义，直接返回就好
            return entities;
        }

        List<VoiceEvaluationDetailedEntity> result = new ArrayList<>(entities.size());
        UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
        String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
        List<VoiceEvaluationDetailedEntity> batchList = new ArrayList<>(100);
        List<Long> batchIdList = new ArrayList<>(100);
        for (VoiceEvaluationDetailedEntity entity : entities) {
            if (entity.getId() == null ) {
                throw new HttpCodeException(400, ErrorCodeEnum.PARAM_PRIMARY_KEY_REQUIRED.code);
            }
                entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
                entity.setTargetInitialScore(null != entity.getTargetInitialScore() ? entity.getTargetInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setTargetFinalScore(null != entity.getTargetFinalScore() ? entity.getTargetFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setTargetToneScore(null != entity.getTargetToneScore() ? entity.getTargetToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setPredictedInitialScore(null != entity.getPredictedInitialScore() ? entity.getPredictedInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setPredictedFinalScore(null != entity.getPredictedFinalScore() ? entity.getPredictedFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setPredictedToneScore(null != entity.getPredictedToneScore() ? entity.getPredictedToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setInitialScore(null != entity.getInitialScore() ? entity.getInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setFinalScore(null != entity.getFinalScore() ? entity.getFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setToneScore(null != entity.getToneScore() ? entity.getToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setOverallScore(null != entity.getOverallScore() ? entity.getOverallScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);

            entityValidate(entity, updateFields);
            batchList.add(entity);
            batchIdList.add(entity.getId());
            if (batchList.size() >= 100) {
                mapper.batchUpdate(batchList, updateFields);
                // 查询更新后的行数据，返回数据库里最新的结果给调用方
                AbstractQueryFilter inQueryFilter = new InQueryFilter()
                    .left(new ColumnQueryFilter("VoiceEvaluationDetailed", "voice_evaluation_detailed", "id", "id"))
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
                .left(new ColumnQueryFilter("VoiceEvaluationDetailed", "voice_evaluation_detailed", "id", "id"))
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
        VoiceEvaluationDetailedEntity entity = mapper.selectOne( id ); 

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
            .left(new ColumnQueryFilter("VoiceEvaluationDetailed", "voice_evaluation_detailed", "id", "id"))
            .right(new ListLiteralQueryFilter(ids));
        preHandleQueryExpression(inQueryFilter);
        List<VoiceEvaluationDetailedEntity>  entities = mapper.selectList(inQueryFilter);
        for (VoiceEvaluationDetailedEntity entity : entities) {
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
            List<VoiceEvaluationDetailedEntity> data = ExcelUtil.read(file.getInputStream(), type, VoiceEvaluationDetailedEntity.class, entityFieldTitleNameMap);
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
    public VoiceEvaluationDetailedEntity createOrUpdate(VoiceEvaluationDetailedEntity entity, List<String> updateFields) {
        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, VoiceEvaluationDetailedEntity.class);
        }

        if ( entity.getId() == null ) { 
            // insert
            entity = create(entity);
        }  else {
            VoiceEvaluationDetailedEntity existEntity = mapper.selectOne(entity.getId()); 
            if (null == existEntity) {
                // insert
                entity.setCreatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
                String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
                entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
                entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
                entity.setTargetInitialScore(null != entity.getTargetInitialScore() ? entity.getTargetInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setTargetFinalScore(null != entity.getTargetFinalScore() ? entity.getTargetFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setTargetToneScore(null != entity.getTargetToneScore() ? entity.getTargetToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setPredictedInitialScore(null != entity.getPredictedInitialScore() ? entity.getPredictedInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setPredictedFinalScore(null != entity.getPredictedFinalScore() ? entity.getPredictedFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setPredictedToneScore(null != entity.getPredictedToneScore() ? entity.getPredictedToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setInitialScore(null != entity.getInitialScore() ? entity.getInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setFinalScore(null != entity.getFinalScore() ? entity.getFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setToneScore(null != entity.getToneScore() ? entity.getToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setOverallScore(null != entity.getOverallScore() ? entity.getOverallScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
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
    public long updateBy(VoiceEvaluationDetailedEntity entity, List<String> updateFields, AbstractQueryFilter filter) {

        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, VoiceEvaluationDetailedEntity.class);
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
            entity.setTargetInitialScore(null != entity.getTargetInitialScore() ? entity.getTargetInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setTargetFinalScore(null != entity.getTargetFinalScore() ? entity.getTargetFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setTargetToneScore(null != entity.getTargetToneScore() ? entity.getTargetToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setPredictedInitialScore(null != entity.getPredictedInitialScore() ? entity.getPredictedInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setPredictedFinalScore(null != entity.getPredictedFinalScore() ? entity.getPredictedFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setPredictedToneScore(null != entity.getPredictedToneScore() ? entity.getPredictedToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setInitialScore(null != entity.getInitialScore() ? entity.getInitialScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setFinalScore(null != entity.getFinalScore() ? entity.getFinalScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setToneScore(null != entity.getToneScore() ? entity.getToneScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setOverallScore(null != entity.getOverallScore() ? entity.getOverallScore().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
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

    protected void entityValidate(VoiceEvaluationDetailedEntity entity, List<String> updateFields) {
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