package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.repository.LCAPBatchUpdateDeptUserCustomizeServiceMapper; 
import java.util.Arrays; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AEEB828FDE3AE90342EE6479C9466DF2; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserDeptMappingService; 

@Service
public class LCAPBatchUpdateDeptUserCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPBatchUpdateDeptUserCustomizeServiceMapper lCAPBatchUpdateDeptUserCustomizeServiceMapper;

    @Autowired
    private LCAPUserDeptMappingService lCAPUserDeptMappingService;

    public String lCAPBatchUpdateDeptUser(List<String> userIds, String deptId, String oldDeptId) {
        List<LCAPUserDeptMapping> userDeptMapList = new ArrayList<>();
        List<AnonymousStructure_AEEB828FDE3AE90342EE6479C9466DF2> userDeptMapListTemp = new ArrayList<>();
        List<AnonymousStructure_AEEB828FDE3AE90342EE6479C9466DF2> newUserDeptMapList = new ArrayList<>();
        List<LCAPUserDeptMapping> updateMapList = new ArrayList<>();
        List<Long> removeDeptMap = new ArrayList<>();
        List<String> userIdList = new ArrayList<>();
        List<String> userResult = new ArrayList<>();
        String result = "";
        if (CommonFunctionUtil.hasValue(userIds, deptId, oldDeptId)) {
            userDeptMapListTemp = lCAPBatchUpdateDeptUserCustomizeServiceMapper.getAnonymousStructure_AEEB828FDE3AE90342EE6479C9466DF2(oldDeptId, userIds); 
            if (CommonFunctionUtil.hasValue(userDeptMapListTemp)) {
                userDeptMapList = CommonFunctionUtil.listTransform(userDeptMapListTemp, (item) -> item.lCAPUserDeptMapping); 
                userIdList = CommonFunctionUtil.listTransform(userDeptMapList, (item) -> item.userId); 
                newUserDeptMapList = lCAPBatchUpdateDeptUserCustomizeServiceMapper.getAnonymousStructure_AEEB828FDE3AE90342EE6479C9466DF21(userIdList, deptId); 
                if (CommonFunctionUtil.hasValue(newUserDeptMapList)) {
                    userResult = CommonFunctionUtil.listTransform(newUserDeptMapList, (item) -> item.lCAPUserDeptMapping.userId); 
                } else {
                } 

                for (Long index = 0L; index < userDeptMapList.size(); index++) {
                    LCAPUserDeptMapping item = userDeptMapList.get(index.intValue());
                    if (CommonFunctionUtil.contains(userResult, item.userId)) {
                        if ((CommonFunctionUtil.notEquals(deptId, oldDeptId))) {
                            CommonFunctionUtil.add(removeDeptMap, CommonFunctionUtil.clone(item.id));
                        } else {
                        } 

                    } else {
                        item.deptId = deptId; 
                        item.isDeptLeader = 0L; 
                        CommonFunctionUtil.add(updateMapList, CommonFunctionUtil.clone(item));
                    } 

                } 

                if (CommonFunctionUtil.hasValue(updateMapList)) {
                    lCAPUserDeptMappingService.batchUpdate(updateMapList, Arrays.asList("id", "deptId", "isDeptLeader"));
                } else {
                } 

                if (CommonFunctionUtil.hasValue(removeDeptMap)) {
                    lCAPUserDeptMappingService.batchDelete(removeDeptMap);
                } else {
                } 

            } else {
                result = "本部门所选用户已不存在"; 
            } 

        } else {
        } 

        return result;
    } 

}
