package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B5031BE337A8E75F153A8EDD97EDE05B; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.repository.DelUserInfoCustomizeServiceMapper; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserRoleMappingService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class DelUserInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DelUserInfoCustomizeServiceMapper delUserInfoCustomizeServiceMapper;

    @Autowired
    private LCAPUserService lCAPUserService;

    @Autowired
    private LCAPUserRoleMappingService lCAPUserRoleMappingService;

    public void delUserInfo() {
        AnonymousStructure_B5031BE337A8E75F153A8EDD97EDE05B userInfo = new AnonymousStructure_B5031BE337A8E75F153A8EDD97EDE05B();
        userInfo = CommonFunctionUtil.listHead(CommonFunctionUtil.listTransform(delUserInfoCustomizeServiceMapper.getAnonymousStructure_B5031BE337A8E75F153A8EDD97EDE05B(GlobalContext.getSessionVariable().currentUser), (item) -> item)); 
        if (CommonFunctionUtil.hasValue(userInfo.lCAPUser.id, userInfo.lCAPUserRoleMapping.id)) {
            lCAPUserService.delete(userInfo.lCAPUser.id);
            lCAPUserRoleMappingService.delete(userInfo.lCAPUserRoleMapping.id);
            LCAP_LOGGER.info(CommonFunctionUtil.toString("删除成功"));
        } else {
        } 

        return ;
    } 

}
