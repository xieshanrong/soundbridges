package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_47C167E7217746A55100F50A57F637C0; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.repository.LCAPLoadAddRoleUserTableViewCustomizeServiceMapper; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LCAPLoadAddRoleUserTableViewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoadAddRoleUserTableViewCustomizeServiceMapper lCAPLoadAddRoleUserTableViewCustomizeServiceMapper;

    public List<AnonymousStructure_47C167E7217746A55100F50A57F637C0> lCAPLoadAddRoleUserTableView(List<String> userIds, Long roleId) {
        List<AnonymousStructure_47C167E7217746A55100F50A57F637C0> result = new ArrayList<>();
        userIds = CommonFunctionUtil.listTransform(lCAPLoadAddRoleUserTableViewCustomizeServiceMapper.getAnonymousStructure_99BA20F3093BB3AC3F3CA0BCA6D65EB8(roleId), (item) -> item.lCAPUserRoleMapping.userId); 
        result = lCAPLoadAddRoleUserTableViewCustomizeServiceMapper.getAnonymousStructure_47C167E7217746A55100F50A57F637C0(userIds); 
        return result;
    } 

}
