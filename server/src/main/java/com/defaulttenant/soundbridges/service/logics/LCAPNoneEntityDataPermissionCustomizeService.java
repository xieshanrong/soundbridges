package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPEntityMeta; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.annotation.datapermission.common.structure.ColumnRule; 
import com.netease.lowcode.annotation.datapermission.common.structure.DataPermission; 
import com.netease.lowcode.annotation.datapermission.common.structure.ResourceDataPermission; 
import com.netease.lowcode.annotation.datapermission.common.structure.RowRule; 
import com.netease.lowcode.annotation.datapermission.entity.structure.EntityPropertyStructure; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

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
            if (Buildins.function().equals(_it0, "notLogin")) {
                for (Long index = 0L; index < entityNames.size(); index++) {
                    String item = entityNames.get(index.intValue());
                    Buildins.function().clear(columnRules, "shallow");
                    entityMeta = lCAPGetEntityMetaByNameCustomizeService.lCAPGetEntityMetaByName(item); 
                    for (Long index1 = 0L; index1 < entityMeta.properties.size(); index1++) {
                        EntityPropertyStructure item1 = entityMeta.properties.get(index1.intValue());
                        columnRule.propertyName = item1.propertyName; 
                        columnRule.columnRuleType = "readWrite"; 

                        Buildins.function().add(columnRules, Buildins.function().clone(columnRule));
                    } 

                    dataPermission.param.columnRules = columnRules; 
                    dataPermission.param.rowRule = null; 

                    resDataPermission.resourceName = item; 
                    resDataPermission.dataPermissions = Buildins.function().newWithInitiation(new ArrayList<DataPermission>(), _list1 -> {
    _list1.add(dataPermission.param);
} ); 
                    resDataPermission.resourceType = "entity"; 

                    Buildins.function().add(result, Buildins.function().clone(resDataPermission));
                } 

            } else if (Buildins.function().equals(_it0, "notRole")) {
                for (Long index = 0L; index < entityNames.size(); index++) {
                    String item = entityNames.get(index.intValue());
                    resDataPermission.resourceType = "entity"; 
                    resDataPermission.resourceName = item; 
                    resDataPermission.dataPermissions = Buildins.function().New(List.class); 

                    Buildins.function().add(result, Buildins.function().clone(resDataPermission));
                } 

            } else {
                for (Long index = 0L; index < entityNames.size(); index++) {
                    String item = entityNames.get(index.intValue());
                    rowRule.items = Buildins.function().New(List.class); 
                    rowRule.relation = "and"; 
                    rowRule.children = Buildins.function().New(List.class); 

                    dataPermission.param.rowRule = rowRule; 
                    dataPermission.param.columnRules = Buildins.function().New(List.class); 

                    resDataPermission.dataPermissions = Buildins.function().newWithInitiation(new ArrayList<DataPermission>(), _list1 -> {
    _list1.add(dataPermission.param);
} ); 
                    resDataPermission.resourceType = "entity"; 
                    resDataPermission.resourceName = item; 

                    Buildins.function().add(result, Buildins.function().clone(resDataPermission));
                } 

            } 

        } 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("实体数据无权限处理返回值：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
