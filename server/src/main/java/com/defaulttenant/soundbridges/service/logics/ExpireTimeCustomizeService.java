package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.time.ZonedDateTime; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.repository.ExpireTimeCustomizeServiceMapper; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_77099D2E65E5815F41E8F5A3D2D84138; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.service.entities.UserWaringEntityService; 

@Service
public class ExpireTimeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ExpireTimeCustomizeServiceMapper expireTimeCustomizeServiceMapper;

    @Autowired
    private UserWaringEntityService userWaringEntityService;

    public void expireTime() {
        List<AnonymousStructure_77099D2E65E5815F41E8F5A3D2D84138> res = new ArrayList<>();
        ZonedDateTime nowTime = ZonedDateTime.now();
        List<Long> ids = new ArrayList<>();
        nowTime = CommonFunctionUtil.currDateTime("global"); 
        res = expireTimeCustomizeServiceMapper.getAnonymousStructure_77099D2E65E5815F41E8F5A3D2D84138(nowTime); 
        if (CommonFunctionUtil.hasValue(res)) {
            ids = CommonFunctionUtil.listTransform(res, (item) -> item.userWaring.id); 
            userWaringEntityService.batchDelete(ids);
        } else {
        } 

        return ;
    } 

}
