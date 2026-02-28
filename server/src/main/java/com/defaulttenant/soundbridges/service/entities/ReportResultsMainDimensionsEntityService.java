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
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainDimensionsEntity;
import com.defaulttenant.soundbridges.domain.enumeration.*;
import com.defaulttenant.soundbridges.domain.structure.*;
import com.defaulttenant.soundbridges.exception.ErrorManager;
import com.defaulttenant.soundbridges.exception.HttpCodeException;
import com.defaulttenant.soundbridges.repository.entities.ReportResultsMainDimensionsEntityMapper;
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
* auto generate ReportResultsMainDimensionsEntityService ServiceImpl
*
* @author sys
*/
@Service
public class ReportResultsMainDimensionsEntityService extends AbstractService {
    @Autowired
    private ReportResultsMainDimensionsEntityMapper mapper;
    @Autowired
    private RelationInnerService relationInnerService;

    private Map<String, String> entityFieldNameTitleMap = new LinkedHashMap<String, String>();
    private Map<String, String> entityFieldTitleNameMap = new LinkedHashMap<String, String>();
    private Map<String, String> entityFiledColumnNameMap = new LinkedHashMap<>();

    public ReportResultsMainDimensionsEntityService() {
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
        entityFieldNameTitleMap.put("reportResultsMainId", "报告结果主表id");
        entityFieldTitleNameMap.put("报告结果主表id", "reportResultsMainId");
        entityFiledColumnNameMap.put("reportResultsMainId", "report_results_main_id");
        entityFieldNameTitleMap.put("normal_count", "正常发音的音节数量");
        entityFieldTitleNameMap.put("正常发音的音节数量", "normal_count");
        entityFiledColumnNameMap.put("normal_count", "normal_count");
        entityFieldNameTitleMap.put("normal_avg_score", "正常发音的平均综合得分（0.0-1.0）");
        entityFieldTitleNameMap.put("正常发音的平均综合得分（0.0-1.0）", "normal_avg_score");
        entityFiledColumnNameMap.put("normal_avg_score", "normal_avg_score");
        entityFieldNameTitleMap.put("deformation_count", "变形发音的音节数量");
        entityFieldTitleNameMap.put("变形发音的音节数量", "deformation_count");
        entityFiledColumnNameMap.put("deformation_count", "deformation_count");
        entityFieldNameTitleMap.put("deformation_avg_score", "变形发音的平均综合得分（0.0-1.0）");
        entityFieldTitleNameMap.put("变形发音的平均综合得分（0.0-1.0）", "deformation_avg_score");
        entityFiledColumnNameMap.put("deformation_avg_score", "deformation_avg_score");
        entityFieldNameTitleMap.put("problem_ratio", "问题占比，即变形发音数量占总数的比例（0.0-1.0）");
        entityFieldTitleNameMap.put("问题占比，即变形发音数量占总数的比例（0.0-1.0）", "problem_ratio");
        entityFiledColumnNameMap.put("problem_ratio", "problem_ratio");
        entityFieldNameTitleMap.put("sort", "排序");
        entityFieldTitleNameMap.put("排序", "sort");
        entityFiledColumnNameMap.put("sort", "sort");
        entityFieldNameTitleMap.put("dimension", "维度信息");
        entityFieldTitleNameMap.put("维度信息", "dimension");
        entityFiledColumnNameMap.put("dimension", "dimension");
    }

    /**
    * auto gen list method
    **/
    public List<ReportResultsMainDimensionsEntity> list(AbstractQueryFilter queryFilter) {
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

            List<ReportResultsMainDimensionsEntity> data = list(queryFilter);
            String storeFilePath = ExcelUtil.write(data, ReportResultsMainDimensionsEntity.class, exportFieldMap);
            Resource resource = null;
            String contentType = null;
            resource = new FileUrlResource(storeFilePath);
            contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
            if (contentType == null) {
                contentType = "application/octet-stream";
            }
            return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + ReportResultsMainDimensionsEntity.class.getSimpleName() + ".xlsx\"")
                .body(resource);
        } catch (Exception e) {
            throw new HttpCodeException(500, e);
        }
    }

        /**
         * auto gen get method
         **/
        public ReportResultsMainDimensionsEntity get( Long id ) { 
            if ( id == null ) { 
                throw new HttpCodeException(400, ErrorCodeEnum.PARAM_PRIMARY_KEY_REQUIRED.code);
            }

            ReportResultsMainDimensionsEntity entity = mapper.selectOne( id ); 

            return entity;
        }

    /**
    * auto gen create method
    **/
    @Transactional(rollbackFor = Exception.class)
    public ReportResultsMainDimensionsEntity create(ReportResultsMainDimensionsEntity entity) {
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
        entity.setNormal_avg_score(null != entity.getNormal_avg_score() ? entity.getNormal_avg_score().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
        entity.setDeformation_avg_score(null != entity.getDeformation_avg_score() ? entity.getDeformation_avg_score().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
        entity.setProblem_ratio(null != entity.getProblem_ratio() ? entity.getProblem_ratio().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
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
    public List<ReportResultsMainDimensionsEntity> batchCreate(List<ReportResultsMainDimensionsEntity> entities) {
        if (null == entities || entities.isEmpty()) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_NOTHING_TODO.code);
        }

        UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
        String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();

        // fill default value
        List<ReportResultsMainDimensionsEntity> batchList = new ArrayList<>(100);
        for (ReportResultsMainDimensionsEntity entity : entities) {
            entity.setId(SnowflakeIdWorker.getInstance().nextId());
            entity.setCreatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
            entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
            entity.setNormal_avg_score(null != entity.getNormal_avg_score() ? entity.getNormal_avg_score().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setDeformation_avg_score(null != entity.getDeformation_avg_score() ? entity.getDeformation_avg_score().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setProblem_ratio(null != entity.getProblem_ratio() ? entity.getProblem_ratio().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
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
    public ReportResultsMainDimensionsEntity update(ReportResultsMainDimensionsEntity entity, List<String> updateFields) {
        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, "ReportResultsMainDimensionsEntity");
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
            entity.setNormal_avg_score(null != entity.getNormal_avg_score() ? entity.getNormal_avg_score().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setDeformation_avg_score(null != entity.getDeformation_avg_score() ? entity.getDeformation_avg_score().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setProblem_ratio(null != entity.getProblem_ratio() ? entity.getProblem_ratio().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entityValidate(entity, updateFields);
            mapper.update(entity, updateFields);

            return get(entity.getId());
        }
    }

    /**
    * auto gen batchUpdate method
    **/
    @Transactional(rollbackFor = Exception.class)
    public List<ReportResultsMainDimensionsEntity> batchUpdate(List<ReportResultsMainDimensionsEntity> entities, List<String> updateFields) {
        if (null == entities || entities.isEmpty()) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_NOTHING_TODO.code);
        }

        if (updateFields != null && updateFields.size() == 1 && updateFields.contains("id")) {
            // 进行局部更新的字段是主键，这种情况是没意义，直接返回就好
            return entities;
        }

        List<ReportResultsMainDimensionsEntity> result = new ArrayList<>(entities.size());
        UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
        String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
        List<ReportResultsMainDimensionsEntity> batchList = new ArrayList<>(100);
        List<Long> batchIdList = new ArrayList<>(100);
        for (ReportResultsMainDimensionsEntity entity : entities) {
            if (entity.getId() == null ) {
                throw new HttpCodeException(400, ErrorCodeEnum.PARAM_PRIMARY_KEY_REQUIRED.code);
            }
                entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
                entity.setNormal_avg_score(null != entity.getNormal_avg_score() ? entity.getNormal_avg_score().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setDeformation_avg_score(null != entity.getDeformation_avg_score() ? entity.getDeformation_avg_score().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setProblem_ratio(null != entity.getProblem_ratio() ? entity.getProblem_ratio().setScale(2, BigDecimal.ROUND_HALF_UP) : null);

            entityValidate(entity, updateFields);
            batchList.add(entity);
            batchIdList.add(entity.getId());
            if (batchList.size() >= 100) {
                mapper.batchUpdate(batchList, updateFields);
                // 查询更新后的行数据，返回数据库里最新的结果给调用方
                AbstractQueryFilter inQueryFilter = new InQueryFilter()
                    .left(new ColumnQueryFilter("ReportResultsMainDimensions", "report_results_main_dimensions", "id", "id"))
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
                .left(new ColumnQueryFilter("ReportResultsMainDimensions", "report_results_main_dimensions", "id", "id"))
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
        ReportResultsMainDimensionsEntity entity = mapper.selectOne( id ); 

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
            .left(new ColumnQueryFilter("ReportResultsMainDimensions", "report_results_main_dimensions", "id", "id"))
            .right(new ListLiteralQueryFilter(ids));
        preHandleQueryExpression(inQueryFilter);
        List<ReportResultsMainDimensionsEntity>  entities = mapper.selectList(inQueryFilter);
        for (ReportResultsMainDimensionsEntity entity : entities) {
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
            List<ReportResultsMainDimensionsEntity> data = ExcelUtil.read(file.getInputStream(), type, ReportResultsMainDimensionsEntity.class, entityFieldTitleNameMap);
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
    public ReportResultsMainDimensionsEntity createOrUpdate(ReportResultsMainDimensionsEntity entity, List<String> updateFields) {
        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, ReportResultsMainDimensionsEntity.class);
        }

        if ( entity.getId() == null ) { 
            // insert
            entity = create(entity);
        }  else {
            ReportResultsMainDimensionsEntity existEntity = mapper.selectOne(entity.getId()); 
            if (null == existEntity) {
                // insert
                entity.setCreatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
                String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
                entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
                entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
                entity.setNormal_avg_score(null != entity.getNormal_avg_score() ? entity.getNormal_avg_score().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setDeformation_avg_score(null != entity.getDeformation_avg_score() ? entity.getDeformation_avg_score().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
                entity.setProblem_ratio(null != entity.getProblem_ratio() ? entity.getProblem_ratio().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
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
    public long updateBy(ReportResultsMainDimensionsEntity entity, List<String> updateFields, AbstractQueryFilter filter) {

        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, ReportResultsMainDimensionsEntity.class);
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
            entity.setNormal_avg_score(null != entity.getNormal_avg_score() ? entity.getNormal_avg_score().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setDeformation_avg_score(null != entity.getDeformation_avg_score() ? entity.getDeformation_avg_score().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
            entity.setProblem_ratio(null != entity.getProblem_ratio() ? entity.getProblem_ratio().setScale(2, BigDecimal.ROUND_HALF_UP) : null);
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

    protected void entityValidate(ReportResultsMainDimensionsEntity entity, List<String> updateFields) {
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