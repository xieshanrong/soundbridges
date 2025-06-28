package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import java.util.HashMap; 
import java.util.ArrayList; 
import com.netease.lowcode.annotation.datapermission.common.structure.RowRule; 
import com.netease.lowcode.annotation.datapermission.common.structure.DataPermission; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5; 
import com.defaulttenant.soundbridges.repository.LCAPGetEntityDataPermissionsCustomizeServiceMapper; 
import com.netease.lowcode.annotation.datapermission.common.structure.RowRuleItem; 
import java.util.Map; 
import com.netease.lowcode.annotation.datapermission.common.structure.ColumnRule; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRowRuleItem; 
import org.slf4j.LoggerFactory; 
import com.netease.lowcode.annotation.datapermission.common.structure.ResourceDataPermission; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPColumnRule; 

@Service
public class LCAPGetEntityDataPermissionsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetEntityDataPermissionsCustomizeServiceMapper lCAPGetEntityDataPermissionsCustomizeServiceMapper;

    @Autowired
    private LCAPNoneEntityDataPermissionCustomizeService lCAPNoneEntityDataPermissionCustomizeService;

    @Autowired
    private LCAPGetRowRuleByDataPermissionIdCustomizeService lCAPGetRowRuleByDataPermissionIdCustomizeService;

    @Autowired
    private LCAPGetUnderlingUserNameByUserIdCustomizeService lCAPGetUnderlingUserNameByUserIdCustomizeService;

    @Autowired
    private LCAPGetDeptAndUnderlingUserNameByUserIdCustomizeService lCAPGetDeptAndUnderlingUserNameByUserIdCustomizeService;

    @Autowired
    private LCAPGetDeptIdByUserIdCustomizeService lCAPGetDeptIdByUserIdCustomizeService;

    @Autowired
    private LCAPGetColumnRuleByDataPermissionIdCustomizeService lCAPGetColumnRuleByDataPermissionIdCustomizeService;

    public List<ResourceDataPermission> lCAPGetEntityDataPermissions(List<String> entityNames) {
        List<Long> userRole = new ArrayList<>();
        List<AnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5> dataPerList = new ArrayList<>();
        Map<String, List<AnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5>> filterDataPerList = new HashMap<>();
        List<String> filterDataPerNameList = new ArrayList<>();
        List<String> nonDataPerList = new ArrayList<>();
        List<ResourceDataPermission> resDataPermissionList = new ArrayList<>();
        List<AnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5> roleDataPermissionList = new ArrayList<>();
        ResourceDataPermission resDataPermission = new ResourceDataPermission();
        List<LCAPRowRuleItem> rowRuleList = new ArrayList<>();
        RowRuleItem rowRuleItem = new RowRuleItem();
        List<RowRuleItem> rowRuleItemList = new ArrayList<>();
        RowRule rowRule = new RowRule();
        List<LCAPColumnRule> columnRuleList = new ArrayList<>();
        ColumnRule columnRule = new ColumnRule();
        List<ColumnRule> columnRules = new ArrayList<>();
        DataPermission dataPermission = new DataPermission();
        List<DataPermission> dataPermissionList = new ArrayList<>();
        List<ResourceDataPermission> result = new ArrayList<>();
        if (CommonFunctionUtil.hasValue(GlobalContext.getSessionVariable().currentUser, GlobalContext.getSessionVariable().currentUser.userId, entityNames)) {
            userRole = lCAPGetEntityDataPermissionsCustomizeServiceMapper.getLong(GlobalContext.getSessionVariable().currentUser); 
            if (CommonFunctionUtil.hasValue(userRole)) {
                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("有角色：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(userRole))).toString()));
                dataPerList = lCAPGetEntityDataPermissionsCustomizeServiceMapper.getAnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5(entityNames, userRole); 
                if (CommonFunctionUtil.hasValue(dataPerList)) {
                    LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("有角色，上报数据权限：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(dataPerList))).toString()));
                    filterDataPerList = CommonFunctionUtil.listGroupBy(dataPerList, (item) -> item.lCAPDataPermission.resourceName); 
                    filterDataPerNameList = CommonFunctionUtil.mapKeys(filterDataPerList); 
                    for (Long index = 0L; index < entityNames.size(); index++) {
                        String item = entityNames.get(index.intValue());
                        if (CommonFunctionUtil.contains(filterDataPerNameList, item)) {
                        } else {
                            CommonFunctionUtil.add(nonDataPerList, item);
                        } 

                    } 

                    LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("不在数据权限表中的name：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(nonDataPerList))).toString()));
                    CommonFunctionUtil.addAll(resDataPermissionList, lCAPNoneEntityDataPermissionCustomizeService.lCAPNoneEntityDataPermission(nonDataPerList, "default"));
                    for (Long index = 0L; index < filterDataPerNameList.size(); index++) {
                        String item = filterDataPerNameList.get(index.intValue());
                        roleDataPermissionList = CommonFunctionUtil.mapGet(filterDataPerList, item); 
                        for (Long index1 = 0L; index1 < roleDataPermissionList.size(); index1++) {
                            AnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5 item1 = roleDataPermissionList.get(index1.intValue());
                            resDataPermission.resourceName = item1.lCAPDataPermission.resourceName; 
                            resDataPermission.resourceType = item1.lCAPDataPermission.resourceType; 

                            rowRuleList = lCAPGetRowRuleByDataPermissionIdCustomizeService.lCAPGetRowRuleByDataPermissionId(item1.lCAPDataPermission.id); 
                            rowRule = CommonFunctionUtil.New(RowRule.class); 
                            if ((CommonFunctionUtil.hasValue(item1.lCAPDataPermission.rowRuleType) && (CommonFunctionUtil.equals(item1.lCAPDataPermission.rowRuleType, "self")))) {
                                rowRuleItem.comparison = "equal"; 
                                rowRuleItem.propertyName = "createdBy"; 
                                rowRuleItem.values = CommonFunctionUtil.newWithInitiation(new ArrayList<String>(), _list1 -> {
    _list1.add(GlobalContext.getSessionVariable().currentUser.userName);
} ); 

                                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("行权限类型为本人")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                                CommonFunctionUtil.add(rowRuleItemList, CommonFunctionUtil.clone(rowRuleItem));
                            } else if ((CommonFunctionUtil.hasValue(item1.lCAPDataPermission.rowRuleType) && (CommonFunctionUtil.equals(item1.lCAPDataPermission.rowRuleType, "underling")))) {
                                rowRuleItem.comparison = "in"; 
                                rowRuleItem.propertyName = "createdBy"; 
                                rowRuleItem.values = lCAPGetUnderlingUserNameByUserIdCustomizeService.lCAPGetUnderlingUserNameByUserId(); 

                                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("行权限类型为本人及下属")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                                CommonFunctionUtil.add(rowRuleItemList, CommonFunctionUtil.clone(rowRuleItem));
                            } else if ((CommonFunctionUtil.hasValue(item1.lCAPDataPermission.rowRuleType) && (CommonFunctionUtil.equals(item1.lCAPDataPermission.rowRuleType, "department")))) {
                                rowRuleItem.comparison = "in"; 
                                rowRuleItem.propertyName = "createdBy"; 
                                rowRuleItem.values = lCAPGetDeptAndUnderlingUserNameByUserIdCustomizeService.lCAPGetDeptAndUnderlingUserNameByUserId(GlobalContext.getSessionVariable().currentUser.userId); 

                                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("行权限类型为本部门及下级部门")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                                CommonFunctionUtil.add(rowRuleItemList, CommonFunctionUtil.clone(rowRuleItem));
                            } else if ((CommonFunctionUtil.hasValue(item1.lCAPDataPermission.rowRuleType) && (CommonFunctionUtil.equals(item1.lCAPDataPermission.rowRuleType, "all")))) {
                                rowRuleItem.comparison = "greaterEquals"; 
                                rowRuleItem.propertyName = "id"; 
                                rowRuleItem.values = CommonFunctionUtil.newWithInitiation(new ArrayList<String>(), _list1 -> {
    _list1.add("-1");
} ); 

                                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("行权限类型为全部")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                                CommonFunctionUtil.add(rowRuleItemList, CommonFunctionUtil.clone(rowRuleItem));
                            } else {
                                for (Long index2 = 0L; index2 < rowRuleList.size(); index2++) {
                                    LCAPRowRuleItem item2 = rowRuleList.get(index2.intValue());
                                    if ((CommonFunctionUtil.hasValue(item2.valuesType) && (CommonFunctionUtil.equals(item2.valuesType, "登录信息变量")))) {
{
                                            String _it0 = CommonFunctionUtil.listHead(item2.values);
                                            if (CommonFunctionUtil.equals(_it0, "登录用户名")) {
                                                rowRuleItem.comparison = item2.comparison; 
                                                rowRuleItem.propertyName = item2.propertyName; 
                                                rowRuleItem.values = CommonFunctionUtil.newWithInitiation(new ArrayList<String>(), _list1 -> {
    _list1.add(GlobalContext.getSessionVariable().currentUser.userName);
} ); 

                                                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("登录用户名值")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                                            } else if (CommonFunctionUtil.equals(_it0, "登录用户ID")) {
                                                rowRuleItem.comparison = item2.comparison; 
                                                rowRuleItem.propertyName = item2.propertyName; 
                                                rowRuleItem.values = CommonFunctionUtil.newWithInitiation(new ArrayList<String>(), _list1 -> {
    _list1.add(GlobalContext.getSessionVariable().currentUser.userId);
} ); 

                                                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("登录用户ID值")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                                            } else if (CommonFunctionUtil.equals(_it0, "登录用户部门标识")) {
                                                rowRuleItem.comparison = item2.comparison; 
                                                rowRuleItem.propertyName = item2.propertyName; 
                                                rowRuleItem.values = lCAPGetDeptIdByUserIdCustomizeService.lCAPGetDeptIdByUserId(GlobalContext.getSessionVariable().currentUser.userId); 

                                                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("登录用户部门标识值")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                                            } else {
                                                rowRuleItem = CommonFunctionUtil.New(RowRuleItem.class); 
                                                LCAP_LOGGER.warn(CommonFunctionUtil.toString("登录信息变量有误"));
                                            } 

                                        } 
                                    } else {
                                        rowRuleItem.comparison = item2.comparison; 
                                        rowRuleItem.propertyName = item2.propertyName; 
                                        rowRuleItem.values = item2.values; 

                                        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("行权限固定值")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                                    } 

                                    CommonFunctionUtil.add(rowRuleItemList, CommonFunctionUtil.clone(rowRuleItem));
                                } 

                            } 

                            if ((CommonFunctionUtil.hasValue(item1.lCAPDataPermission.rowRuleType) && (CommonFunctionUtil.equals(item1.lCAPDataPermission.rowRuleType, "all")))) {
                                rowRule = null; 
                            } else {
                                rowRule.items = rowRuleItemList; 
                                rowRule.relation = item1.lCAPDataPermission.relation; 
                                rowRule.children = CommonFunctionUtil.New(List.class); 

                            } 

                            columnRuleList = lCAPGetColumnRuleByDataPermissionIdCustomizeService.lCAPGetColumnRuleByDataPermissionId(item1.lCAPDataPermission.id); 
                            for (Long index2 = 0L; index2 < columnRuleList.size(); index2++) {
                                LCAPColumnRule item2 = columnRuleList.get(index2.intValue());
                                columnRule.propertyName = item2.propertyName; 
                                columnRule.columnRuleType = item2.columnRuleType; 

                                CommonFunctionUtil.add(columnRules, CommonFunctionUtil.clone(columnRule));
                            } 

                            dataPermission.rowRule = rowRule; 
                            dataPermission.columnRules = columnRules; 

                            CommonFunctionUtil.add(dataPermissionList, CommonFunctionUtil.clone(dataPermission));
                            CommonFunctionUtil.clear(rowRuleItemList, "shallow");
                            CommonFunctionUtil.clear(columnRules, "shallow");
                        } 

                        resDataPermission.dataPermissions = dataPermissionList; 
                        CommonFunctionUtil.add(resDataPermissionList, CommonFunctionUtil.clone(resDataPermission));
                        CommonFunctionUtil.clear(dataPermissionList, "shallow");
                    } 

                    LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("实体数据权限：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(resDataPermissionList))).toString()));
                    result = resDataPermissionList; 
                } else {
                    LCAP_LOGGER.info(CommonFunctionUtil.toString("有角色，数据未赋予权限"));
                    result = lCAPNoneEntityDataPermissionCustomizeService.lCAPNoneEntityDataPermission(entityNames, "hasRole"); 
                } 

            } else {
                LCAP_LOGGER.info(CommonFunctionUtil.toString("无角色，数据无权限"));
                result = lCAPNoneEntityDataPermissionCustomizeService.lCAPNoneEntityDataPermission(entityNames, "notRole"); 
            } 

        } else {
            LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("未登录，数据无权限或无实体名集合：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(entityNames))).toString()));
            result = lCAPNoneEntityDataPermissionCustomizeService.lCAPNoneEntityDataPermission(entityNames, "notLogin"); 
        } 

        return result;
    } 

}
