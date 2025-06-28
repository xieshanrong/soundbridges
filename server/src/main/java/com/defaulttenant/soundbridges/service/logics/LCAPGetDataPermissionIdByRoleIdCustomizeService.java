package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.repository.LCAPGetDataPermissionIdByRoleIdCustomizeServiceMapper; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LCAPGetDataPermissionIdByRoleIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetDataPermissionIdByRoleIdCustomizeServiceMapper lCAPGetDataPermissionIdByRoleIdCustomizeServiceMapper;

    public List<Long> lCAPGetDataPermissionIdByRoleId(Long roleId) {
        List<AnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5> search = new ArrayList<>();
        List<Long> result = new ArrayList<>();
        if (CommonFunctionUtil.hasValue(roleId)) {
            search = lCAPGetDataPermissionIdByRoleIdCustomizeServiceMapper.getAnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5(roleId); 
            if (CommonFunctionUtil.hasValue(search)) {
                result = CommonFunctionUtil.listTransform(search, (item) -> item.lCAPDataPermission.id); 
            } else {
                result = CommonFunctionUtil.New(List.class); 
            } 

        } else {
            result = CommonFunctionUtil.New(List.class); 
        } 

        return result;
    } 

}
