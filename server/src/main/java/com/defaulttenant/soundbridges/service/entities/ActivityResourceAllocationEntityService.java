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
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceAllocationEntity;
import com.defaulttenant.soundbridges.domain.enumeration.*;
import com.defaulttenant.soundbridges.domain.enumeration.ActivityResourceTypesEnum;
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum;
import com.defaulttenant.soundbridges.domain.structure.*;
import com.defaulttenant.soundbridges.exception.ErrorManager;
import com.defaulttenant.soundbridges.exception.HttpCodeException;
import com.defaulttenant.soundbridges.repository.entities.ActivityResourceAllocationEntityMapper;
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
* auto generate ActivityResourceAllocationEntityService ServiceImpl
*
* @author sys
*/
@Service
public class ActivityResourceAllocationEntityService extends AbstractService {
    @Autowired
    private ActivityResourceAllocationEntityMapper mapper;
    @Autowired
    private RelationInnerService relationInnerService;

    private Map<String, String> entityFieldNameTitleMap = new LinkedHashMap<String, String>();
    private Map<String, String> entityFieldTitleNameMap = new LinkedHashMap<String, String>();
    private Map<String, String> entityFiledColumnNameMap = new LinkedHashMap<>();

    public ActivityResourceAllocationEntityService() {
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
        entityFieldNameTitleMap.put("channelCode", "渠道ID");
        entityFieldTitleNameMap.put("渠道ID", "channelCode");
        entityFiledColumnNameMap.put("channelCode", "channel_code");
        entityFieldNameTitleMap.put("subChannelCode", "子渠道ID");
        entityFieldTitleNameMap.put("子渠道ID", "subChannelCode");
        entityFiledColumnNameMap.put("subChannelCode", "sub_channel_code");
        entityFieldNameTitleMap.put("salesId", "销售品ID");
        entityFieldTitleNameMap.put("销售品ID", "salesId");
        entityFiledColumnNameMap.put("salesId", "sales_id");
        entityFieldNameTitleMap.put("salesName", "销售品名称");
        entityFieldTitleNameMap.put("销售品名称", "salesName");
        entityFiledColumnNameMap.put("salesName", "sales_name");
        entityFieldNameTitleMap.put("amount", "价格");
        entityFieldTitleNameMap.put("价格", "amount");
        entityFiledColumnNameMap.put("amount", "amount");
        entityFieldNameTitleMap.put("marketingCode", "营销活动编码");
        entityFieldTitleNameMap.put("营销活动编码", "marketingCode");
        entityFiledColumnNameMap.put("marketingCode", "marketing_code");
        entityFieldNameTitleMap.put("prodId", "组合产品ID");
        entityFieldTitleNameMap.put("组合产品ID", "prodId");
        entityFiledColumnNameMap.put("prodId", "prod_id");
        entityFieldNameTitleMap.put("prodName", "组合产品名称");
        entityFieldTitleNameMap.put("组合产品名称", "prodName");
        entityFiledColumnNameMap.put("prodName", "prod_name");
        entityFieldNameTitleMap.put("isUse", "是否使用 1：是 0：否");
        entityFieldTitleNameMap.put("是否使用 1：是 0：否", "isUse");
        entityFiledColumnNameMap.put("isUse", "is_use");
        entityFieldNameTitleMap.put("startTime", "有效开始时间");
        entityFieldTitleNameMap.put("有效开始时间", "startTime");
        entityFiledColumnNameMap.put("startTime", "start_time");
        entityFieldNameTitleMap.put("endTime", "有效结束时间");
        entityFieldTitleNameMap.put("有效结束时间", "endTime");
        entityFiledColumnNameMap.put("endTime", "end_time");
        entityFieldNameTitleMap.put("resourceType", "资源类型");
        entityFieldTitleNameMap.put("资源类型", "resourceType");
        entityFiledColumnNameMap.put("resourceType", "resource_type");
        entityFieldNameTitleMap.put("resourceName", "资源名称");
        entityFieldTitleNameMap.put("资源名称", "resourceName");
        entityFiledColumnNameMap.put("resourceName", "resource_name");
        entityFieldNameTitleMap.put("quantity", "数量");
        entityFieldTitleNameMap.put("数量", "quantity");
        entityFiledColumnNameMap.put("quantity", "quantity");
        entityFieldNameTitleMap.put("sKUName", "SKU名称");
        entityFieldTitleNameMap.put("SKU名称", "sKUName");
        entityFiledColumnNameMap.put("sKUName", "s_k_u_name");
        entityFieldNameTitleMap.put("sKUId", "SKUID");
        entityFieldTitleNameMap.put("SKUID", "sKUId");
        entityFiledColumnNameMap.put("sKUId", "s_k_u_id");
        entityFieldNameTitleMap.put("eventTheme", "活动主题 （含子主题）");
        entityFieldTitleNameMap.put("活动主题 （含子主题）", "eventTheme");
        entityFiledColumnNameMap.put("eventTheme", "event_theme");
        entityFieldNameTitleMap.put("remainingQuantity", "剩余数量");
        entityFieldTitleNameMap.put("剩余数量", "remainingQuantity");
        entityFiledColumnNameMap.put("remainingQuantity", "remaining_quantity");
        entityFieldNameTitleMap.put("issuedQuantity", "放数量");
        entityFieldTitleNameMap.put("放数量", "issuedQuantity");
        entityFiledColumnNameMap.put("issuedQuantity", "issued_quantity");
        entityFieldNameTitleMap.put("version", "乐观锁版本号，用于库存扣减并发控制，更新时自增1");
        entityFieldTitleNameMap.put("乐观锁版本号，用于库存扣减并发控制，更新时自增1", "version");
        entityFiledColumnNameMap.put("version", "version");
    }

    /**
    * auto gen list method
    **/
    public List<ActivityResourceAllocationEntity> list(AbstractQueryFilter queryFilter) {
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

            List<ActivityResourceAllocationEntity> data = list(queryFilter);
            String storeFilePath = ExcelUtil.write(data, ActivityResourceAllocationEntity.class, exportFieldMap);
            Resource resource = null;
            String contentType = null;
            resource = new FileUrlResource(storeFilePath);
            contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
            if (contentType == null) {
                contentType = "application/octet-stream";
            }
            return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + ActivityResourceAllocationEntity.class.getSimpleName() + ".xlsx\"")
                .body(resource);
        } catch (Exception e) {
            throw new HttpCodeException(500, e);
        }
    }

        /**
         * auto gen get method
         **/
        public ActivityResourceAllocationEntity get( Long id ) { 
            if ( id == null ) { 
                throw new HttpCodeException(400, ErrorCodeEnum.PARAM_PRIMARY_KEY_REQUIRED.code);
            }

            ActivityResourceAllocationEntity entity = mapper.selectOne( id ); 

            return entity;
        }

    /**
    * auto gen create method
    **/
    @Transactional(rollbackFor = Exception.class)
    public ActivityResourceAllocationEntity create(ActivityResourceAllocationEntity entity) {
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
        entity.setSubChannelCode(getOrDefault(entity.getSubChannelCode(), ""));
        entity.setSalesId(getOrDefault(entity.getSalesId(), ""));
        entity.setSalesName(getOrDefault(entity.getSalesName(), ""));
        entity.setAmount(getOrDefault(entity.getAmount(), ""));
        entity.setMarketingCode(getOrDefault(entity.getMarketingCode(), ""));
        entity.setProdId(getOrDefault(entity.getProdId(), ""));
        entity.setProdName(getOrDefault(entity.getProdName(), ""));
        entity.setIsUse(getOrDefault(entity.getIsUse(), IsUseEnumEnum.FIELD_0));
        entity.setStartTime(getOrDefault(entity.getStartTime(), ZonedDateTime.now()));
        entity.setEndTime(getOrDefault(entity.getEndTime(), ZonedDateTime.now()));
        entity.setResourceType(getOrDefault(entity.getResourceType(), null));
        entity.setResourceName(getOrDefault(entity.getResourceName(), ""));
        entity.setQuantity(getOrDefault(entity.getQuantity(), 0L));
        entity.setSKUName(getOrDefault(entity.getSKUName(), ""));
        entity.setSKUId(getOrDefault(entity.getSKUId(), ""));
        entity.setEventTheme(getOrDefault(entity.getEventTheme(), ""));
        entity.setRemainingQuantity(getOrDefault(entity.getRemainingQuantity(), 0L));
        entity.setIssuedQuantity(getOrDefault(entity.getIssuedQuantity(), 0L));
        entity.setVersion(getOrDefault(entity.getVersion(), 0L));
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
    public List<ActivityResourceAllocationEntity> batchCreate(List<ActivityResourceAllocationEntity> entities) {
        if (null == entities || entities.isEmpty()) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_NOTHING_TODO.code);
        }

        UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
        String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();

        // fill default value
        List<ActivityResourceAllocationEntity> batchList = new ArrayList<>(100);
        for (ActivityResourceAllocationEntity entity : entities) {
            entity.setId(SnowflakeIdWorker.getInstance().nextId());
            entity.setCreatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
            entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
            entity.setSubChannelCode(getOrDefault(entity.getSubChannelCode(), ""));
            entity.setSalesId(getOrDefault(entity.getSalesId(), ""));
            entity.setSalesName(getOrDefault(entity.getSalesName(), ""));
            entity.setAmount(getOrDefault(entity.getAmount(), ""));
            entity.setMarketingCode(getOrDefault(entity.getMarketingCode(), ""));
            entity.setProdId(getOrDefault(entity.getProdId(), ""));
            entity.setProdName(getOrDefault(entity.getProdName(), ""));
            entity.setIsUse(getOrDefault(entity.getIsUse(), IsUseEnumEnum.FIELD_0));
            entity.setStartTime(getOrDefault(entity.getStartTime(), ZonedDateTime.now()));
            entity.setEndTime(getOrDefault(entity.getEndTime(), ZonedDateTime.now()));
            entity.setResourceType(getOrDefault(entity.getResourceType(), null));
            entity.setResourceName(getOrDefault(entity.getResourceName(), ""));
            entity.setQuantity(getOrDefault(entity.getQuantity(), 0L));
            entity.setSKUName(getOrDefault(entity.getSKUName(), ""));
            entity.setSKUId(getOrDefault(entity.getSKUId(), ""));
            entity.setEventTheme(getOrDefault(entity.getEventTheme(), ""));
            entity.setRemainingQuantity(getOrDefault(entity.getRemainingQuantity(), 0L));
            entity.setIssuedQuantity(getOrDefault(entity.getIssuedQuantity(), 0L));
            entity.setVersion(getOrDefault(entity.getVersion(), 0L));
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
    public ActivityResourceAllocationEntity update(ActivityResourceAllocationEntity entity, List<String> updateFields) {
        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, "ActivityResourceAllocationEntity");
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
    public List<ActivityResourceAllocationEntity> batchUpdate(List<ActivityResourceAllocationEntity> entities, List<String> updateFields) {
        if (null == entities || entities.isEmpty()) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_NOTHING_TODO.code);
        }

        if (updateFields != null && updateFields.size() == 1 && updateFields.contains("id")) {
            // 进行局部更新的字段是主键，这种情况是没意义，直接返回就好
            return entities;
        }

        List<ActivityResourceAllocationEntity> result = new ArrayList<>(entities.size());
        UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
        String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
        List<ActivityResourceAllocationEntity> batchList = new ArrayList<>(100);
        List<Long> batchIdList = new ArrayList<>(100);
        for (ActivityResourceAllocationEntity entity : entities) {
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
                    .left(new ColumnQueryFilter("ActivityResourceAllocation", "activity_resource_allocation", "id", "id"))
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
                .left(new ColumnQueryFilter("ActivityResourceAllocation", "activity_resource_allocation", "id", "id"))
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
        ActivityResourceAllocationEntity entity = mapper.selectOne( id ); 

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
            .left(new ColumnQueryFilter("ActivityResourceAllocation", "activity_resource_allocation", "id", "id"))
            .right(new ListLiteralQueryFilter(ids));
        preHandleQueryExpression(inQueryFilter);
        List<ActivityResourceAllocationEntity>  entities = mapper.selectList(inQueryFilter);
        for (ActivityResourceAllocationEntity entity : entities) {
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
            List<ActivityResourceAllocationEntity> data = ExcelUtil.read(file.getInputStream(), type, ActivityResourceAllocationEntity.class, entityFieldTitleNameMap);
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
    public ActivityResourceAllocationEntity createOrUpdate(ActivityResourceAllocationEntity entity, List<String> updateFields) {
        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, ActivityResourceAllocationEntity.class);
        }

        if ( entity.getId() == null ) { 
            // insert
            entity = create(entity);
        }  else {
            ActivityResourceAllocationEntity existEntity = mapper.selectOne(entity.getId()); 
            if (null == existEntity) {
                // insert
                entity.setCreatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
                String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
                entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
                entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
                entity.setSubChannelCode(getOrDefault(entity.getSubChannelCode(), ""));
                entity.setSalesId(getOrDefault(entity.getSalesId(), ""));
                entity.setSalesName(getOrDefault(entity.getSalesName(), ""));
                entity.setAmount(getOrDefault(entity.getAmount(), ""));
                entity.setMarketingCode(getOrDefault(entity.getMarketingCode(), ""));
                entity.setProdId(getOrDefault(entity.getProdId(), ""));
                entity.setProdName(getOrDefault(entity.getProdName(), ""));
                entity.setIsUse(getOrDefault(entity.getIsUse(), IsUseEnumEnum.FIELD_0));
                entity.setStartTime(getOrDefault(entity.getStartTime(), ZonedDateTime.now()));
                entity.setEndTime(getOrDefault(entity.getEndTime(), ZonedDateTime.now()));
                entity.setResourceType(getOrDefault(entity.getResourceType(), null));
                entity.setResourceName(getOrDefault(entity.getResourceName(), ""));
                entity.setQuantity(getOrDefault(entity.getQuantity(), 0L));
                entity.setSKUName(getOrDefault(entity.getSKUName(), ""));
                entity.setSKUId(getOrDefault(entity.getSKUId(), ""));
                entity.setEventTheme(getOrDefault(entity.getEventTheme(), ""));
                entity.setRemainingQuantity(getOrDefault(entity.getRemainingQuantity(), 0L));
                entity.setIssuedQuantity(getOrDefault(entity.getIssuedQuantity(), 0L));
                entity.setVersion(getOrDefault(entity.getVersion(), 0L));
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
    public long updateBy(ActivityResourceAllocationEntity entity, List<String> updateFields, AbstractQueryFilter filter) {

        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, ActivityResourceAllocationEntity.class);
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

    protected void entityValidate(ActivityResourceAllocationEntity entity, List<String> updateFields) {
        if ((null == updateFields || updateFields.contains("subChannelCode")) && null == entity.getSubChannelCode()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性subChannelCode不能为空");
        }
        if ((null == updateFields || updateFields.contains("salesId")) && null == entity.getSalesId()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性salesId不能为空");
        }
        if ((null == updateFields || updateFields.contains("salesName")) && null == entity.getSalesName()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性salesName不能为空");
        }
        if ((null == updateFields || updateFields.contains("amount")) && null == entity.getAmount()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性amount不能为空");
        }
        if ((null == updateFields || updateFields.contains("marketingCode")) && null == entity.getMarketingCode()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性marketingCode不能为空");
        }
        if ((null == updateFields || updateFields.contains("prodId")) && null == entity.getProdId()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性prodId不能为空");
        }
        if ((null == updateFields || updateFields.contains("prodName")) && null == entity.getProdName()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性prodName不能为空");
        }
        if ((null == updateFields || updateFields.contains("isUse")) && null == entity.getIsUse()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性isUse不能为空");
        }
        if ((null == updateFields || updateFields.contains("startTime")) && null == entity.getStartTime()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性startTime不能为空");
        }
        if ((null == updateFields || updateFields.contains("endTime")) && null == entity.getEndTime()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性endTime不能为空");
        }
        if ((null == updateFields || updateFields.contains("resourceType")) && null == entity.getResourceType()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性resourceType不能为空");
        }
        if ((null == updateFields || updateFields.contains("resourceName")) && null == entity.getResourceName()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性resourceName不能为空");
        }
        if ((null == updateFields || updateFields.contains("quantity")) && null == entity.getQuantity()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性quantity不能为空");
        }
        if ((null == updateFields || updateFields.contains("sKUName")) && null == entity.getSKUName()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性sKUName不能为空");
        }
        if ((null == updateFields || updateFields.contains("sKUId")) && null == entity.getSKUId()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性sKUId不能为空");
        }
        if ((null == updateFields || updateFields.contains("eventTheme")) && null == entity.getEventTheme()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性eventTheme不能为空");
        }
        if ((null == updateFields || updateFields.contains("remainingQuantity")) && null == entity.getRemainingQuantity()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性remainingQuantity不能为空");
        }
        if ((null == updateFields || updateFields.contains("issuedQuantity")) && null == entity.getIssuedQuantity()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性issuedQuantity不能为空");
        }
        if ((null == updateFields || updateFields.contains("version")) && null == entity.getVersion()) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性version不能为空");
        }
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