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
import com.defaulttenant.soundbridges.domain.entities.AgreementEntity;
import com.defaulttenant.soundbridges.domain.enumeration.*;
import com.defaulttenant.soundbridges.domain.enumeration.BtnShowEnumEnum;
import com.defaulttenant.soundbridges.domain.structure.*;
import com.defaulttenant.soundbridges.exception.ErrorManager;
import com.defaulttenant.soundbridges.exception.HttpCodeException;
import com.defaulttenant.soundbridges.repository.entities.AgreementEntityMapper;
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
* auto generate AgreementEntityService ServiceImpl
*
* @author sys
*/
@Service
public class AgreementEntityService extends AbstractService {
    @Autowired
    private AgreementEntityMapper mapper;
    @Autowired
    private RelationInnerService relationInnerService;

    private Map<String, String> entityFieldNameTitleMap = new LinkedHashMap<String, String>();
    private Map<String, String> entityFieldTitleNameMap = new LinkedHashMap<String, String>();
    private Map<String, String> entityFiledColumnNameMap = new LinkedHashMap<>();

    public AgreementEntityService() {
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
        entityFieldNameTitleMap.put("userAgent", "用户协议");
        entityFieldTitleNameMap.put("用户协议", "userAgent");
        entityFiledColumnNameMap.put("userAgent", "user_agent");
        entityFieldNameTitleMap.put("privacyAgreement", "隐私协议");
        entityFieldTitleNameMap.put("隐私协议", "privacyAgreement");
        entityFiledColumnNameMap.put("privacyAgreement", "privacy_agreement");
        entityFieldNameTitleMap.put("privacyAbstract", "隐私协议摘要");
        entityFieldTitleNameMap.put("隐私协议摘要", "privacyAbstract");
        entityFiledColumnNameMap.put("privacyAbstract", "privacy_abstract");
        entityFieldNameTitleMap.put("personalInformationList", "个人信息明细清单");
        entityFieldTitleNameMap.put("个人信息明细清单", "personalInformationList");
        entityFiledColumnNameMap.put("personalInformationList", "personal_information_list");
        entityFieldNameTitleMap.put("thirdPartyInformationList", "第三方信息共享清单");
        entityFieldTitleNameMap.put("第三方信息共享清单", "thirdPartyInformationList");
        entityFiledColumnNameMap.put("thirdPartyInformationList", "third_party_information_list");
        entityFieldNameTitleMap.put("btnVideoOrAudio", "音视频按钮控制");
        entityFieldTitleNameMap.put("音视频按钮控制", "btnVideoOrAudio");
        entityFiledColumnNameMap.put("btnVideoOrAudio", "btn_video_or_audio");
        entityFieldNameTitleMap.put("childrenPrivacy", "儿童隐私政策");
        entityFieldTitleNameMap.put("儿童隐私政策", "childrenPrivacy");
        entityFiledColumnNameMap.put("childrenPrivacy", "children_privacy");
    }

    /**
    * auto gen list method
    **/
    public List<AgreementEntity> list(AbstractQueryFilter queryFilter) {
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

            List<AgreementEntity> data = list(queryFilter);
            String storeFilePath = ExcelUtil.write(data, AgreementEntity.class, exportFieldMap);
            Resource resource = null;
            String contentType = null;
            resource = new FileUrlResource(storeFilePath);
            contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
            if (contentType == null) {
                contentType = "application/octet-stream";
            }
            return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + AgreementEntity.class.getSimpleName() + ".xlsx\"")
                .body(resource);
        } catch (Exception e) {
            throw new HttpCodeException(500, e);
        }
    }

        /**
         * auto gen get method
         **/
        public AgreementEntity get( Long id ) { 
            if ( id == null ) { 
                throw new HttpCodeException(400, ErrorCodeEnum.PARAM_PRIMARY_KEY_REQUIRED.code);
            }

            AgreementEntity entity = mapper.selectOne( id ); 

            return entity;
        }

    /**
    * auto gen create method
    **/
    @Transactional(rollbackFor = Exception.class)
    public AgreementEntity create(AgreementEntity entity) {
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
        entity.setBtnVideoOrAudio(getOrDefault(entity.getBtnVideoOrAudio(), BtnShowEnumEnum.FIELD_1));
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
    public List<AgreementEntity> batchCreate(List<AgreementEntity> entities) {
        if (null == entities || entities.isEmpty()) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_NOTHING_TODO.code);
        }

        UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
        String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();

        // fill default value
        List<AgreementEntity> batchList = new ArrayList<>(100);
        for (AgreementEntity entity : entities) {
            entity.setId(SnowflakeIdWorker.getInstance().nextId());
            entity.setCreatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
            entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
            entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
            entity.setBtnVideoOrAudio(getOrDefault(entity.getBtnVideoOrAudio(), BtnShowEnumEnum.FIELD_1));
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
    public AgreementEntity update(AgreementEntity entity, List<String> updateFields) {
        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, "AgreementEntity");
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
    public List<AgreementEntity> batchUpdate(List<AgreementEntity> entities, List<String> updateFields) {
        if (null == entities || entities.isEmpty()) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_NOTHING_TODO.code);
        }

        if (updateFields != null && updateFields.size() == 1 && updateFields.contains("id")) {
            // 进行局部更新的字段是主键，这种情况是没意义，直接返回就好
            return entities;
        }

        List<AgreementEntity> result = new ArrayList<>(entities.size());
        UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
        String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
        List<AgreementEntity> batchList = new ArrayList<>(100);
        List<Long> batchIdList = new ArrayList<>(100);
        for (AgreementEntity entity : entities) {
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
                    .left(new ColumnQueryFilter("Agreement", "agreement", "id", "id"))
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
                .left(new ColumnQueryFilter("Agreement", "agreement", "id", "id"))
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
        AgreementEntity entity = mapper.selectOne( id ); 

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
            .left(new ColumnQueryFilter("Agreement", "agreement", "id", "id"))
            .right(new ListLiteralQueryFilter(ids));
        preHandleQueryExpression(inQueryFilter);
        List<AgreementEntity>  entities = mapper.selectList(inQueryFilter);
        for (AgreementEntity entity : entities) {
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
            List<AgreementEntity> data = ExcelUtil.read(file.getInputStream(), type, AgreementEntity.class, entityFieldTitleNameMap);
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
    public AgreementEntity createOrUpdate(AgreementEntity entity, List<String> updateFields) {
        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, AgreementEntity.class);
        }

        if ( entity.getId() == null ) { 
            // insert
            entity = create(entity);
        }  else {
            AgreementEntity existEntity = mapper.selectOne(entity.getId()); 
            if (null == existEntity) {
                // insert
                entity.setCreatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                entity.setUpdatedTime(ZonedDateTime.now(ZoneId.of("UTC")));
                UserContext.UserInfo currentUserInfo = UserContext.getCurrentUserInfo();
                String currentUserName = null == currentUserInfo ? null : currentUserInfo.getUserName();
                entity.setCreatedBy(StringUtils.isBlank(entity.getCreatedBy()) ? currentUserName : entity.getCreatedBy());
                entity.setUpdatedBy(StringUtils.isBlank(entity.getUpdatedBy()) ? currentUserName : entity.getUpdatedBy());
                entity.setBtnVideoOrAudio(getOrDefault(entity.getBtnVideoOrAudio(), BtnShowEnumEnum.FIELD_1));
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
    public long updateBy(AgreementEntity entity, List<String> updateFields, AbstractQueryFilter filter) {

        if (null == entity) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, AgreementEntity.class);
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

    protected void entityValidate(AgreementEntity entity, List<String> updateFields) {
        if ((null == updateFields || updateFields.contains("userAgent")) && null != entity.getUserAgent() && entity.getUserAgent().length() > 16777215L) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性userAgent长度不能超过16777215，当前值'" + entity.getUserAgent() + "'");
        }
        if ((null == updateFields || updateFields.contains("privacyAgreement")) && null != entity.getPrivacyAgreement() && entity.getPrivacyAgreement().length() > 16777215L) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性privacyAgreement长度不能超过16777215，当前值'" + entity.getPrivacyAgreement() + "'");
        }
        if ((null == updateFields || updateFields.contains("privacyAbstract")) && null != entity.getPrivacyAbstract() && entity.getPrivacyAbstract().length() > 16777215L) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性privacyAbstract长度不能超过16777215，当前值'" + entity.getPrivacyAbstract() + "'");
        }
        if ((null == updateFields || updateFields.contains("personalInformationList")) && null != entity.getPersonalInformationList() && entity.getPersonalInformationList().length() > 16777215L) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性personalInformationList长度不能超过16777215，当前值'" + entity.getPersonalInformationList() + "'");
        }
        if ((null == updateFields || updateFields.contains("thirdPartyInformationList")) && null != entity.getThirdPartyInformationList() && entity.getThirdPartyInformationList().length() > 16777215L) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性thirdPartyInformationList长度不能超过16777215，当前值'" + entity.getThirdPartyInformationList() + "'");
        }
        if ((null == updateFields || updateFields.contains("childrenPrivacy")) && null != entity.getChildrenPrivacy() && entity.getChildrenPrivacy().length() > 16777215L) {
            throw ErrorManager.ofDatabaseConstraintViolationError("属性childrenPrivacy长度不能超过16777215，当前值'" + entity.getChildrenPrivacy() + "'");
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