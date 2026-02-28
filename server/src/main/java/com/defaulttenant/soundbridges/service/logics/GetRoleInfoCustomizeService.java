package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 
import com.defaulttenant.soundbridges.repository.GetRoleInfoCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetRoleInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetRoleInfoCustomizeServiceMapper getRoleInfoCustomizeServiceMapper;

    public Long getRoleInfo() {
        List<LCAPRole> roleList = new ArrayList<>();
        Long result = 0L;
        roleList = Buildins.function().listTransform(getRoleInfoCustomizeServiceMapper.getAnonymousStructure_46AD55010541A3F74DAF15343A168E9E(), (item) -> item.lCAPRole); 
        if ((Buildins.function().length(roleList).compareTo(0L) > 0)) {
            result = Buildins.function().listHead(roleList).id; 
        } else {
        } 

        return result;
    } 

}
