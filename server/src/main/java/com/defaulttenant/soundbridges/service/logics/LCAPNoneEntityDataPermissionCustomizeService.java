package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import com.netease.lowcode.annotation.datapermission.common.structure.RowRule; 
import com.defaulttenant.soundbridges.domain.entities.LCAPEntityMeta; 
import com.netease.lowcode.annotation.datapermission.common.structure.DataPermission; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.netease.lowcode.annotation.datapermission.common.structure.ColumnRule; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import org.slf4j.Logger; 
import com.netease.lowcode.annotation.datapermission.entity.structure.EntityPropertyStructure; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.netease.lowcode.annotation.datapermission.common.structure.ResourceDataPermission; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LCAPNoneEntityDataPermissionCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetEntityMetaByNameCustomizeService lCAPGetEntityMetaByNameCustomizeService;

    public List<ResourceDataPermission> lCAPNoneEntityDataPermission(List<String> entityNames, String permissiontype) {
        LambdaParamWrapper<DataPermission> dataPermission = new LambdaParamWrapper<>(new DataPermission());
        ResourceDataPermission resDataPermission = new ResourceDataPermission();
        RowRule rowRule = new RowRule();
        LCAPEntityMeta entityMeta = new LCAPEntityMeta();
        ColumnRule columnRule = new ColumnRule();
        List<ColumnRule> columnRules = new ArrayList<>();
        List<ResourceDataPermission> result = new ArrayList<>();
{
            String _it0 = permissiontype;
            if (CommonFunctionUtil.equals(_it0, "notLogin")) {
                for (Long index = 0L; index < entityNames.size(); index++) {
                    String item = entityNames.get(index.intValue());
                    CommonFunctionUtil.clear(columnRules, "shallow");
                    entityMeta = lCAPGetEntityMetaByNameCustomizeService.lCAPGetEntityMetaByName(item); 
                    for (Long index1 = 0L; index1 < entityMeta.properties.size(); index1++) {
                        EntityPropertyStructure item1 = entityMeta.properties.get(index1.intValue());
                        columnRule.propertyName = item1.propertyName; 
                        columnRule.columnRuleType = "readWrite"; 

                        CommonFunctionUtil.add(columnRules, CommonFunctionUtil.clone(columnRule));
                    } 

                    dataPermission.param.columnRules = columnRules; 
                    dataPermission.param.rowRule = null; 

                    resDataPermission.resourceName = item; 
                    resDataPermission.dataPermissions = CommonFunctionUtil.newWithInitiation(new ArrayList<DataPermission>(), _list1 -> {
    _list1.add(dataPermission.param);
} ); 
                    resDataPermission.resourceType = "entity"; 

                    CommonFunctionUtil.add(result, CommonFunctionUtil.clone(resDataPermission));
                } 

            } else if (CommonFunctionUtil.equals(_it0, "notRole")) {
                for (Long index = 0L; index < entityNames.size(); index++) {
                    String item = entityNames.get(index.intValue());
                    resDataPermission.resourceType = "entity"; 
                    resDataPermission.resourceName = item; 
                    resDataPermission.dataPermissions = CommonFunctionUtil.New(List.class); 

                    CommonFunctionUtil.add(result, CommonFunctionUtil.clone(resDataPermission));
                } 

            } else {
                for (Long index = 0L; index < entityNames.size(); index++) {
                    String item = entityNames.get(index.intValue());
                    rowRule.items = CommonFunctionUtil.New(List.class); 
                    rowRule.relation = "and"; 
                    rowRule.children = CommonFunctionUtil.New(List.class); 

                    dataPermission.param.rowRule = rowRule; 
                    dataPermission.param.columnRules = CommonFunctionUtil.New(List.class); 

                    resDataPermission.dataPermissions = CommonFunctionUtil.newWithInitiation(new ArrayList<DataPermission>(), _list1 -> {
    _list1.add(dataPermission.param);
} ); 
                    resDataPermission.resourceType = "entity"; 
                    resDataPermission.resourceName = item; 

                    CommonFunctionUtil.add(result, CommonFunctionUtil.clone(resDataPermission));
                } 

            } 

        } 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("实体数据无权限处理返回值：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
