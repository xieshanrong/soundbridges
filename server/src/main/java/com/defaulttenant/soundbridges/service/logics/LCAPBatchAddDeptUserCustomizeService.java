package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserDeptMappingService; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.IdentifierQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter.Property; 
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.matching.InQueryFilter; 

@Service
public class LCAPBatchAddDeptUserCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPUserDeptMappingService lCAPUserDeptMappingService;

    public void lCAPBatchAddDeptUser(List<String> userIds, String deptId) {
        LambdaParamWrapper<String> deptIdWrapper = new LambdaParamWrapper<>(deptId);
        List<LCAPUserDeptMapping> userDeptMapList = new ArrayList<>();
        if (CommonFunctionUtil.hasValue(deptIdWrapper.param, userIds)) {
            lCAPUserDeptMappingService.deleteBy(new InQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userIds", userIds)));
            userDeptMapList = CommonFunctionUtil.listTransform(userIds, (item) -> CommonFunctionUtil.newWithInitiation(new LCAPUserDeptMapping(), _bean1 -> {
    _bean1.isDeptLeader = 0L; 
    _bean1.deptId = deptIdWrapper.param; 
    _bean1.userId = item; 
} )); 
            lCAPUserDeptMappingService.batchCreate(userDeptMapList);
        } else {
        } 

        return ;
    } 

}
