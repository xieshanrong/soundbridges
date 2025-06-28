package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import java.util.Arrays; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AEEB828FDE3AE90342EE6479C9466DF2; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.LCAPSetDeptLeaderCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserDeptMappingService; 

@Service
public class LCAPSetDeptLeaderCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPSetDeptLeaderCustomizeServiceMapper lCAPSetDeptLeaderCustomizeServiceMapper;

    @Autowired
    private LCAPUserDeptMappingService lCAPUserDeptMappingService;

    public void lCAPSetDeptLeader(String deptId, String userId) {
        LambdaParamWrapper<String> userIdWrapper = new LambdaParamWrapper<>(userId);
        List<AnonymousStructure_AEEB828FDE3AE90342EE6479C9466DF2> userList = new ArrayList<>();
        LCAPUserDeptMapping updateMapping = new LCAPUserDeptMapping();
        if (CommonFunctionUtil.hasValue(deptId, userIdWrapper.param)) {
            userList = lCAPSetDeptLeaderCustomizeServiceMapper.getAnonymousStructure_AEEB828FDE3AE90342EE6479C9466DF2(deptId); 
            for (Long index = 0L; index < userList.size(); index++) {
                AnonymousStructure_AEEB828FDE3AE90342EE6479C9466DF2 item = userList.get(index.intValue());
                if ((CommonFunctionUtil.equals(item.lCAPUserDeptMapping.isDeptLeader, 1L))) {
                    item.lCAPUserDeptMapping.isDeptLeader = 0L; 
                } else {
                } 

            } 

            if (CommonFunctionUtil.hasValue(userList)) {
                lCAPUserDeptMappingService.batchUpdate(CommonFunctionUtil.listTransform(userList, (item) -> item.lCAPUserDeptMapping), Arrays.asList("id", "isDeptLeader"));
                updateMapping = CommonFunctionUtil.listFind(userList, (item) -> (CommonFunctionUtil.equals(item.lCAPUserDeptMapping.userId, userIdWrapper.param))).lCAPUserDeptMapping; 
                updateMapping.isDeptLeader = 1L; 
                if (CommonFunctionUtil.hasValue(updateMapping.id)) {
                    lCAPUserDeptMappingService.update(updateMapping, Arrays.asList("id", "isDeptLeader"));
                } else {
                } 

            } else {
            } 

        } else {
        } 

        return ;
    } 

}
