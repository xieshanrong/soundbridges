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
import com.netease.lowcode.annotation.datapermission.common.structure.RowRuleItem; 
import java.util.Map; 
import com.netease.lowcode.annotation.datapermission.common.structure.ColumnRule; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRowRuleItem; 
import com.netease.lowcode.annotation.datapermission.logic.structure.LogicPropertyStructure; 
import org.slf4j.LoggerFactory; 
import com.netease.lowcode.annotation.datapermission.common.structure.ResourceDataPermission; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.LCAPGetLogicDataPermissionsCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.domain.entities.LCAPColumnRule; 
import com.defaulttenant.soundbridges.domain.entities.LCAPLogicMeta; 

@Service
public class LCAPGetLogicDataPermissionsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetLogicDataPermissionsCustomizeServiceMapper lCAPGetLogicDataPermissionsCustomizeServiceMapper;

    @Autowired
    private LCAPNoneLogicDataPermissionCustomizeService lCAPNoneLogicDataPermissionCustomizeService;

    @Autowired
    private LCAPGetRowRuleByDataPermissionIdCustomizeService lCAPGetRowRuleByDataPermissionIdCustomizeService;

    @Autowired
    private LCAPGetLogicMetaByNameCustomizeService lCAPGetLogicMetaByNameCustomizeService;

    @Autowired
    private LCAPGetUnderlingUserNameByUserIdCustomizeService lCAPGetUnderlingUserNameByUserIdCustomizeService;

    @Autowired
    private LCAPGetDeptAndUnderlingUserNameByUserIdCustomizeService lCAPGetDeptAndUnderlingUserNameByUserIdCustomizeService;

    @Autowired
    private LCAPGetDeptIdByUserIdCustomizeService lCAPGetDeptIdByUserIdCustomizeService;

    @Autowired
    private LCAPGetColumnRuleByDataPermissionIdCustomizeService lCAPGetColumnRuleByDataPermissionIdCustomizeService;

    public List<ResourceDataPermission> lCAPGetLogicDataPermissions(List<String> logicNames) {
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
        LCAPLogicMeta logicMeta = new LCAPLogicMeta();
        List<String> nameList = new ArrayList<>();
        List<ResourceDataPermission> result = new ArrayList<>();
        if (CommonFunctionUtil.hasValue(GlobalContext.getSessionVariable().currentUser, GlobalContext.getSessionVariable().currentUser.userId, logicNames)) {
            userRole = lCAPGetLogicDataPermissionsCustomizeServiceMapper.getLong(GlobalContext.getSessionVariable().currentUser); 
            if (CommonFunctionUtil.hasValue(userRole)) {
                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("有角色：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(userRole))).toString()));
                dataPerList = lCAPGetLogicDataPermissionsCustomizeServiceMapper.getAnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5(userRole, logicNames); 
                if (CommonFunctionUtil.hasValue(dataPerList)) {
                    LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("有角色，上报数据权限：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(dataPerList))).toString()));
                    filterDataPerList = CommonFunctionUtil.listGroupBy(dataPerList, (item) -> item.lCAPDataPermission.resourceName); 
                    filterDataPerNameList = CommonFunctionUtil.mapKeys(filterDataPerList); 
                    for (Long index = 0L; index < logicNames.size(); index++) {
                        String item = logicNames.get(index.intValue());
                        if (CommonFunctionUtil.contains(filterDataPerNameList, item)) {
                        } else {
                            CommonFunctionUtil.add(nonDataPerList, item);
                        } 

                    } 

                    LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("不在数据权限表中的name：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(nonDataPerList))).toString()));
                    CommonFunctionUtil.addAll(resDataPermissionList, lCAPNoneLogicDataPermissionCustomizeService.lCAPNoneLogicDataPermission(nonDataPerList, "default"));
                    for (Long index = 0L; index < filterDataPerNameList.size(); index++) {
                        String item = filterDataPerNameList.get(index.intValue());
                        roleDataPermissionList = CommonFunctionUtil.mapGet(filterDataPerList, item); 
                        for (Long index1 = 0L; index1 < roleDataPermissionList.size(); index1++) {
                            AnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5 item1 = roleDataPermissionList.get(index1.intValue());
                            resDataPermission.resourceName = item1.lCAPDataPermission.resourceName; 
                            resDataPermission.resourceType = item1.lCAPDataPermission.resourceType; 

                            rowRuleList = lCAPGetRowRuleByDataPermissionIdCustomizeService.lCAPGetRowRuleByDataPermissionId(item1.lCAPDataPermission.id); 
                            rowRule = CommonFunctionUtil.New(RowRule.class); 
                            logicMeta = lCAPGetLogicMetaByNameCustomizeService.lCAPGetLogicMetaByName(item1.lCAPDataPermission.resourceName); 
                            if ((CommonFunctionUtil.hasValue(item1.lCAPDataPermission.rowRuleType) && (CommonFunctionUtil.equals(item1.lCAPDataPermission.rowRuleType, "self")))) {
                                for (Long index2 = 0L; index2 < logicMeta.properties.size(); index2++) {
                                    LogicPropertyStructure item2 = logicMeta.properties.get(index2.intValue());
                                    nameList = CommonFunctionUtil.split(item2.propertyName, ".", false); 
{
                                        Boolean _it0 = (CommonFunctionUtil.length(nameList).compareTo(2L) >= 0);
                                        if (CommonFunctionUtil.equals(_it0, true)) {
{
                                                Boolean _it1 = (CommonFunctionUtil.equals(CommonFunctionUtil.get(nameList, 1L), "createdBy"));
                                                if (CommonFunctionUtil.equals(_it1, true)) {
                                                    rowRuleItem.comparison = "equal"; 
                                                    rowRuleItem.values = CommonFunctionUtil.newWithInitiation(new ArrayList<String>(), _list1 -> {
    _list1.add(GlobalContext.getSessionVariable().currentUser.userName);
} ); 
                                                    rowRuleItem.propertyName = item2.propertyName; 

                                                    CommonFunctionUtil.add(rowRuleItemList, CommonFunctionUtil.clone(rowRuleItem));
                                                } else if (CommonFunctionUtil.equals(_it1, false)) {
                                                } else {
                                                } 

                                            } 
                                        } else if (CommonFunctionUtil.equals(_it0, false)) {
{
                                                Boolean _it2 = (CommonFunctionUtil.equals(item2.propertyName, "createdBy"));
                                                if (CommonFunctionUtil.equals(_it2, true)) {
                                                    rowRuleItem.comparison = "equal"; 
                                                    rowRuleItem.values = CommonFunctionUtil.newWithInitiation(new ArrayList<String>(), _list1 -> {
    _list1.add(GlobalContext.getSessionVariable().currentUser.userName);
} ); 
                                                    rowRuleItem.propertyName = item2.propertyName; 

                                                    CommonFunctionUtil.add(rowRuleItemList, CommonFunctionUtil.clone(rowRuleItem));
                                                } else if (CommonFunctionUtil.equals(_it2, false)) {
                                                } else {
                                                } 

                                            } 
                                        } else {
                                        } 

                                    } 
                                } 

                                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("行权限类型为本人")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                            } else if ((CommonFunctionUtil.hasValue(item1.lCAPDataPermission.rowRuleType) && (CommonFunctionUtil.equals(item1.lCAPDataPermission.rowRuleType, "underling")))) {
                                for (Long index2 = 0L; index2 < logicMeta.properties.size(); index2++) {
                                    LogicPropertyStructure item2 = logicMeta.properties.get(index2.intValue());
                                    nameList = CommonFunctionUtil.split(item2.propertyName, ".", false); 
{
                                        Boolean _it3 = (CommonFunctionUtil.length(nameList).compareTo(2L) >= 0);
                                        if (CommonFunctionUtil.equals(_it3, true)) {
{
                                                Boolean _it4 = (CommonFunctionUtil.equals(CommonFunctionUtil.get(nameList, 1L), "createdBy"));
                                                if (CommonFunctionUtil.equals(_it4, true)) {
                                                    rowRuleItem.comparison = "in"; 
                                                    rowRuleItem.values = lCAPGetUnderlingUserNameByUserIdCustomizeService.lCAPGetUnderlingUserNameByUserId(); 
                                                    rowRuleItem.propertyName = item2.propertyName; 

                                                    CommonFunctionUtil.add(rowRuleItemList, CommonFunctionUtil.clone(rowRuleItem));
                                                } else if (CommonFunctionUtil.equals(_it4, false)) {
                                                } else {
                                                } 

                                            } 
                                        } else if (CommonFunctionUtil.equals(_it3, false)) {
{
                                                Boolean _it5 = (CommonFunctionUtil.equals(item2.propertyName, "createdBy"));
                                                if (CommonFunctionUtil.equals(_it5, true)) {
                                                    rowRuleItem.comparison = "in"; 
                                                    rowRuleItem.values = lCAPGetUnderlingUserNameByUserIdCustomizeService.lCAPGetUnderlingUserNameByUserId(); 
                                                    rowRuleItem.propertyName = item2.propertyName; 

                                                    CommonFunctionUtil.add(rowRuleItemList, CommonFunctionUtil.clone(rowRuleItem));
                                                } else if (CommonFunctionUtil.equals(_it5, false)) {
                                                } else {
                                                } 

                                            } 
                                        } else {
                                        } 

                                    } 
                                } 

                                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("行权限类型为本人及下属")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                            } else if ((CommonFunctionUtil.hasValue(item1.lCAPDataPermission.rowRuleType) && (CommonFunctionUtil.equals(item1.lCAPDataPermission.rowRuleType, "department")))) {
                                for (Long index2 = 0L; index2 < logicMeta.properties.size(); index2++) {
                                    LogicPropertyStructure item2 = logicMeta.properties.get(index2.intValue());
                                    nameList = CommonFunctionUtil.split(item2.propertyName, ".", false); 
{
                                        Boolean _it6 = (CommonFunctionUtil.length(nameList).compareTo(2L) >= 0);
                                        if (CommonFunctionUtil.equals(_it6, true)) {
{
                                                Boolean _it7 = (CommonFunctionUtil.equals(CommonFunctionUtil.get(nameList, 1L), "createdBy"));
                                                if (CommonFunctionUtil.equals(_it7, true)) {
                                                    rowRuleItem.comparison = "in"; 
                                                    rowRuleItem.values = lCAPGetDeptAndUnderlingUserNameByUserIdCustomizeService.lCAPGetDeptAndUnderlingUserNameByUserId(GlobalContext.getSessionVariable().currentUser.userId); 
                                                    rowRuleItem.propertyName = item2.propertyName; 

                                                    CommonFunctionUtil.add(rowRuleItemList, CommonFunctionUtil.clone(rowRuleItem));
                                                } else if (CommonFunctionUtil.equals(_it7, false)) {
                                                } else {
                                                } 

                                            } 
                                        } else if (CommonFunctionUtil.equals(_it6, false)) {
{
                                                Boolean _it8 = (CommonFunctionUtil.equals(item2.propertyName, "createdBy"));
                                                if (CommonFunctionUtil.equals(_it8, true)) {
                                                    rowRuleItem.comparison = "in"; 
                                                    rowRuleItem.values = lCAPGetDeptAndUnderlingUserNameByUserIdCustomizeService.lCAPGetDeptAndUnderlingUserNameByUserId(GlobalContext.getSessionVariable().currentUser.userId); 
                                                    rowRuleItem.propertyName = item2.propertyName; 

                                                    CommonFunctionUtil.add(rowRuleItemList, CommonFunctionUtil.clone(rowRuleItem));
                                                } else if (CommonFunctionUtil.equals(_it8, false)) {
                                                } else {
                                                } 

                                            } 
                                        } else {
                                        } 

                                    } 
                                } 

                                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("行权限类型为本部门及下级部门")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                            } else if ((CommonFunctionUtil.hasValue(item1.lCAPDataPermission.rowRuleType) && (CommonFunctionUtil.equals(item1.lCAPDataPermission.rowRuleType, "all")))) {
                                rowRuleItem.comparison = "greaterEquals"; 
                                rowRuleItem.propertyName = "id"; 
                                rowRuleItem.values = CommonFunctionUtil.newWithInitiation(new ArrayList<String>(), _list1 -> {
    _list1.add("-1");
} ); 

                                CommonFunctionUtil.add(rowRuleItemList, CommonFunctionUtil.clone(rowRuleItem));
                                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("行权限类型为全部")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                            } else {
                                for (Long index2 = 0L; index2 < rowRuleList.size(); index2++) {
                                    LCAPRowRuleItem item2 = rowRuleList.get(index2.intValue());
                                    if ((CommonFunctionUtil.hasValue(item2.valuesType) && (CommonFunctionUtil.equals(item2.valuesType, "登录信息变量")))) {
{
                                            String _it9 = CommonFunctionUtil.listHead(item2.values);
                                            if (CommonFunctionUtil.equals(_it9, "登录用户名")) {
                                                rowRuleItem.comparison = item2.comparison; 
                                                rowRuleItem.propertyName = item2.propertyName; 
                                                rowRuleItem.values = CommonFunctionUtil.newWithInitiation(new ArrayList<String>(), _list1 -> {
    _list1.add(GlobalContext.getSessionVariable().currentUser.userName);
} ); 

                                                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("登录用户名值")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                                            } else if (CommonFunctionUtil.equals(_it9, "登录用户ID")) {
                                                rowRuleItem.comparison = item2.comparison; 
                                                rowRuleItem.propertyName = item2.propertyName; 
                                                rowRuleItem.values = CommonFunctionUtil.newWithInitiation(new ArrayList<String>(), _list1 -> {
    _list1.add(GlobalContext.getSessionVariable().currentUser.userId);
} ); 

                                                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("登录用户ID值")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rowRuleItem.values))).toString()));
                                            } else if (CommonFunctionUtil.equals(_it9, "登录用户部门标识")) {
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
                                columnRule.columnRuleType = item2.columnRuleType; 
                                columnRule.propertyName = item2.propertyName; 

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

                    LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("逻辑数据权限：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(resDataPermissionList))).toString()));
                    result = resDataPermissionList; 
                } else {
                    LCAP_LOGGER.info(CommonFunctionUtil.toString("有角色，数据未赋予权限"));
                    result = lCAPNoneLogicDataPermissionCustomizeService.lCAPNoneLogicDataPermission(logicNames, "hasRole"); 
                } 

            } else {
                LCAP_LOGGER.info(CommonFunctionUtil.toString("无角色，数据无权限"));
                result = lCAPNoneLogicDataPermissionCustomizeService.lCAPNoneLogicDataPermission(logicNames, "notRole"); 
            } 

        } else {
            LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("未登录，数据无权限或无逻辑名集合：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(logicNames))).toString()));
            result = lCAPNoneLogicDataPermissionCustomizeService.lCAPNoneLogicDataPermission(logicNames, "notLogin"); 
        } 

        return result;
    } 

}
