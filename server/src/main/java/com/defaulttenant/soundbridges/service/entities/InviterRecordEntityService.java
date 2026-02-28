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
import com.defaulttenant.soundbridges.domain.entities.InviterRecordEntity;
import com.defaulttenant.soundbridges.domain.enumeration.*;
import com.defaulttenant.soundbridges.domain.structure.*;
import com.defaulttenant.soundbridges.exception.ErrorManager;
import com.defaulttenant.soundbridges.exception.HttpCodeException;
import com.defaulttenant.soundbridges.repository.entities.InviterRecordEntityMapper;
import com.defaulttenant.soundbridges.service.dto.filters.*;
import com.defaulttenant.soundbridges.service.dto.filters.atomic.*;
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.matching.*;
import com.defaulttenant.soundbridges.service.dto.filters.logic.unary.*;
import com.defaulttenant.soundbridges.service.entities.AbstractService;
import com.defaulttenant.soundbridges.service.entities.inner.RelationInnerService;
import com.defaulttenant.soundbridges.util.ExcelUtil;
import com.defaulttenant.soundbridges.util.SnowflakeIdWorker;
import com.netease.codewave.nasl.java.tools.Buildins;
import java.time.ZonedDateTime;
/**
* auto generate InviterRecordEntityService ServiceImpl
*
* @author sys
*/
@Service
public class InviterRecordEntityService extends AbstractService {
    @Autowired
    private InviterRecordEntityMapper mapper;
    @Autowired
    private RelationInnerService relationInnerService;

    private Map<String, String> entityFieldNameTitleMap = new LinkedHashMap<String, String>();
    private Map<String, String> entityFieldTitleNameMap = new LinkedHashMap<String, String>();
    private Map<String, String> entityFiledColumnNameMap = new LinkedHashMap<>();

    public InviterRecordEntityService() {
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
        entityFieldNameTitleMap.put("inviterUserId", "邀请人用户id(发起人)");
        entityFieldTitleNameMap.put("邀请人用户id(发起人)", "inviterUserId");
        entityFiledColumnNameMap.put("inviterUserId", "inviter_user_id");
        entityFieldNameTitleMap.put("inviteeUserId", "受邀人用户id");
        entityFieldTitleNameMap.put("受邀人用户id", "inviteeUserId");
        entityFiledColumnNameMap.put("inviteeUserId", "invitee_user_id");
        entityFieldNameTitleMap.put("code", "邀请码");
        entityFieldTitleNameMap.put("邀请码", "code");
        entityFiledColumnNameMap.put("code", "code");
        entityFieldNameTitleMap.put("isAnthClaim", "是否认证领奖(受邀人认证通过并领奖)");
        entityFieldTitleNameMap.put("是否认证领奖(受邀人认证通过并领奖)", "isAnthClaim");
        entityFiledColumnNameMap.put("isAnthClaim", "is_anth_claim");
        entityFieldNameTitleMap.put("phaseOneResults", "阶段一结果(20字跟读)-生成奖励");
        entityFieldTitleNameMap.put("阶段一结果(20字跟读)-生成奖励", "phaseOneResults");
        entityFiledColumnNameMap.put("phaseOneResults", "phase_one_results");
        entityFieldNameTitleMap.put("phaseOneClaim", "阶段一领取(20字跟读)-领取奖励");
        entityFieldTitleNameMap.put("阶段一领取(20字跟读)-领取奖励", "phaseOneClaim");
        entityFiledColumnNameMap.put("phaseOneClaim", "phase_one_claim");
        entityFieldNameTitleMap.put("phaseTwoResults", "阶段二结果(70字跟读)");
        entityFieldTitleNameMap.put("阶段二结果(70字跟读)", "phaseTwoResults");
        entityFiledColumnNameMap.put("phaseTwoResults", "phase_two_results");
        entityFieldNameTitleMap.put("phaseTwoClaim", "阶段二领取(70字跟读)");
        entityFieldTitleNameMap.put("阶段二领取(70字跟读)", "phaseTwoClaim");
        entityFiledColumnNameMap.put("phaseTwoClaim", "phase_two_claim");
        entityFieldNameTitleMap.put("phaseThreeResults", "阶段三结果(170字跟读)");
        entityFieldTitleNameMap.put("阶段三结果(170字跟读)", "phaseThreeResults");
        entityFiledColumnNameMap.put("phaseThreeResults", "phase_three_results");
        entityFieldNameTitleMap.put("phaseThreeClaim", "阶段三领取(170字跟读)");
        entityFieldTitleNameMap.put("阶段三领取(170字跟读)", "phaseThreeClaim");
        entityFiledColumnNameMap.put("phaseThreeClaim", "phase_three_claim");
        entityFieldNameTitleMap.put("phaseOneId", "新春活动阶段一id");
        entityFieldTitleNameMap.put("新春活动阶段一id", "phaseOneId");
        entityFiledColumnNameMap.put("phaseOneId", "phase_one_id");
        entityFieldNameTitleMap.put("phaseTwoId", "新春活动阶段二id");
        entityFieldTitleNameMap.put("新春活动阶段二id", "phaseTwoId");
        entityFiledColumnNameMap.put("phaseTwoId", "phase_two_id");
        entityFieldNameTitleMap.put("phaseThreeId", "新春活动阶段三id");
        entityFieldTitleNameMap.put("新春活动阶段三id", "phaseThreeId");
        entityFiledColumnNameMap.put("phaseThreeId", "phase_three_id");
        entityFieldNameTitleMap.put("taskId", "任务id");
        entityFieldTitleNameMap.put("任务id", "taskId");
        entityFiledColumnNameMap.put("taskId", "task_id");
        entityFieldNameTitleMap.put("phaseFourResults", "分享结果");
        entityFieldTitleNameMap.put("分享结果", "phaseFourResults");
        entityFiledColumnNameMap.put("phaseFourResults", "phase_four_results");
        entityFieldNameTitleMap.put("phaseFourIdClaim", "分享领取");
        entityFieldTitleNameMap.put("分享领取", "phaseFourIdClaim");
        entityFiledColumnNameMap.put("phaseFourIdClaim", "phase_four_id_claim");
        entityFieldNameTitleMap.put("phaseTaskId", "分享任务id");
        entityFieldTitleNameMap.put("分享任务id", "phaseTaskId");
        entityFiledColumnNameMap.put("phaseTaskId", "phase_task_id");
        entityFieldNameTitleMap.put("isUpperLimit", "是否目标上限人员");
        entityFieldTitleNameMap.put("是否目标上限人员", "isUpperLimit");
        entityFiledColumnNameMap.put("isUpperLimit", "is_upper_limit");
    }

    /**
    * auto gen list method
    **/
    public List<InviterRecordEntity> list(AbstractQueryFilter queryFilter) {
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

            List<InviterRecordEntity> data = list(queryFilter);
            String storeFilePath = ExcelUtil.write(data, InviterRecordEntity.class, exportFieldMap);
            Resource resource = null;
            String contentType = null;
            resource = new FileUrlResource(storeFilePath);
            contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
            if (contentType == null) {
                contentType = "application/octet-stream";
            }
            return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + InviterRecordEntity.class.getSimpleName() + ".xlsx\"")
                .body(resource);
        } catch (Exception e) {
            throw new HttpCodeException(500, e);
        }
    }

        /**
         * auto gen get method
         **/
        public InviterRecordEntity get( Long id ) { 
            if ( id == null ) { 
                throw new HttpCodeException(400, ErrorCodeEnum.PARAM_PRIMARY_KEY_REQUIRED.code);
            }

            InviterRecordEntity entity = mapper.selectOne( id ); 

            return entity;
        }

    /**
    * auto gen create method
    **/
    @Transactional(rollbackFor = Exception.class)
    public InviterRecordEntity create(InviterRecordEntity entity) {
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
        entity.setIsAnthClaim(getOrDefault(entity.getIsAnthClaim(), false));
        entity.setIsUpperLimit(getOrDefault(entity.getIsUpperLimit(), false));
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
    public List<InviterRecordEntity> batchCreate(List<InviterRecordEntity> entities) {
        if (null == entities || entities.isEmpty()) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_NOTHING_TODO.code);
        }

        UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
        String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();

        // fill default value
        List<InviterRecordEntity> batchList = new ArrayList<>(100);
        for (InviterRecordEntity entity : entities) {
            entity.setId(SnowflakeIdWorker.getInstance().nextId());
            entity.setCreatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
            entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
            entity.setIsAnthClaim(getOrDefault(entity.getIsAnthClaim(), false));
            entity.setIsUpperLimit(getOrDefault(entity.getIsUpperLimit(), false));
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
    public InviterRecordEntity update(InviterRecordEntity entity, List<String> updateFields) {
        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, "InviterRecordEntity");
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
    public List<InviterRecordEntity> batchUpdate(List<InviterRecordEntity> entities, List<String> updateFields) {
        if (null == entities || entities.isEmpty()) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_NOTHING_TODO.code);
        }

        if (updateFields != null && updateFields.size() == 1 && updateFields.contains("id")) {
            // 进行局部更新的字段是主键，这种情况是没意义，直接返回就好
            return entities;
        }

        List<InviterRecordEntity> result = new ArrayList<>(entities.size());
        UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
        String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
        List<InviterRecordEntity> batchList = new ArrayList<>(100);
        List<Long> batchIdList = new ArrayList<>(100);
        for (InviterRecordEntity entity : entities) {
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
                    .left(new ColumnQueryFilter("InviterRecord", "inviter_record", "id", "id"))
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
                .left(new ColumnQueryFilter("InviterRecord", "inviter_record", "id", "id"))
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
        InviterRecordEntity entity = mapper.selectOne( id ); 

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
            .left(new ColumnQueryFilter("InviterRecord", "inviter_record", "id", "id"))
            .right(new ListLiteralQueryFilter(ids));
        preHandleQueryExpression(inQueryFilter);
        List<InviterRecordEntity>  entities = mapper.selectList(inQueryFilter);
        for (InviterRecordEntity entity : entities) {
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
            List<InviterRecordEntity> data = ExcelUtil.read(file.getInputStream(), type, InviterRecordEntity.class, entityFieldTitleNameMap);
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
    public InviterRecordEntity createOrUpdate(InviterRecordEntity entity, List<String> updateFields) {
        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, InviterRecordEntity.class);
        }

        if ( entity.getId() == null ) { 
            // insert
            entity = create(entity);
        }  else {
            InviterRecordEntity existEntity = mapper.selectOne(entity.getId()); 
            if (null == existEntity) {
                // insert
                entity.setCreatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
                String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
                entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
                entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
                entity.setIsAnthClaim(getOrDefault(entity.getIsAnthClaim(), false));
                entity.setIsUpperLimit(getOrDefault(entity.getIsUpperLimit(), false));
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
    public long updateBy(InviterRecordEntity entity, List<String> updateFields, AbstractQueryFilter filter) {

        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, InviterRecordEntity.class);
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

    protected void entityValidate(InviterRecordEntity entity, List<String> updateFields) {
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