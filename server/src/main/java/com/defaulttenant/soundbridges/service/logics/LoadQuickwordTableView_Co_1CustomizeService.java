package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.QuickCateEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadQuickwordTableView_Co_1CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadQuickwordTableView_Co_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadQuickwordTableView_Co_1CustomizeServiceMapper loadQuickwordTableView_Co_1CustomizeServiceMapper;

    public AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB loadQuickwordTableView_Co_1(Long page, Long size, String sort, String order, QuickCateEntity filter) {
        AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB result = new AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB();
        result = Buildins.function().createListPage(loadQuickwordTableView_Co_1CustomizeServiceMapper.getAnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D(filter, page, size, getTableField("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D", sort), order), loadQuickwordTableView_Co_1CustomizeServiceMapper.countAnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D(filter, page, size, getTableField("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D", sort), order).intValue(), AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadQuickwordTableView_Co_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("quickCate.id", "`quick_cate`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("quickCate.createdTime", "`quick_cate`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("quickCate.updatedTime", "`quick_cate`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("quickCate.createdBy", "`quick_cate`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("quickCate.updatedBy", "`quick_cate`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("quickCate.cateName", "`quick_cate`.`cate_name`");
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("quickCate.createUId", "`quick_cate`.`create_u_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("id", "`quick_cate`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("createdTime", "`quick_cate`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("updatedTime", "`quick_cate`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("createdBy", "`quick_cate`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("updatedBy", "`quick_cate`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("cateName", "`quick_cate`.`cate_name`");
        orderByParamToColumnMap.get("AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D").put("createUId", "`quick_cate`.`create_u_id`");
    } 

    private String getTableField(String structureName, String propertyName) {
        if (null == structureName || null == propertyName || null == orderByParamToColumnMap.get(structureName) || "".equals(propertyName)) {
            return null;
        } 

        if (null == orderByParamToColumnMap.get(structureName).get(propertyName)) {
            throw new HttpCodeException(404, "排序参数{" + propertyName + "}不存在"); 
        } 

        return orderByParamToColumnMap.get(structureName).get(propertyName);
    } 

    private <T> T getObjectTableField(String structureName, T obj, List<String> fieldNames) {
        try {
            T cloneObj = Buildins.function().clone(obj); 
            for (String fieldRef : fieldNames) {
                String[] fieldNameSplit = fieldRef.split("\\."); 
                Field field = obj.getClass().getDeclaredField(fieldNameSplit[0]); 
                Object fieldObject = cloneObj; 
                for (int fieldIndex = 1; fieldIndex < fieldNameSplit.length; fieldIndex++) {
                    fieldObject = field.get(fieldObject); 
                    field = field.getType().getDeclaredField(fieldNameSplit[fieldIndex]); 
                } 
                field.set(fieldObject, getTableField(structureName, String.valueOf(field.get(fieldObject))));
            } 
            return cloneObj;
        } catch (Exception e) {
            throw new HttpCodeException("500", e); 
        } 
    } 

}
