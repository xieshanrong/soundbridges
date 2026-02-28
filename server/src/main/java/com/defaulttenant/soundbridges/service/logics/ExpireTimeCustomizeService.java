package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C626CACBC58BA06887EEAAA70FAD3591; 
import com.defaulttenant.soundbridges.repository.ExpireTimeCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserWaringEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ExpireTimeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ExpireTimeCustomizeServiceMapper expireTimeCustomizeServiceMapper;

    @Autowired
    private UserWaringEntityService userWaringEntityService;

    public void expireTime() {
        List<AnonymousStructure_C626CACBC58BA06887EEAAA70FAD3591> res = new ArrayList<>();
        ZonedDateTime nowTime = ZonedDateTime.now();
        List<Long> ids = new ArrayList<>();
        nowTime = Buildins.function().currDateTime("global"); 
        res = expireTimeCustomizeServiceMapper.getAnonymousStructure_C626CACBC58BA06887EEAAA70FAD3591(nowTime); 
        if (Buildins.function().hasValue(res)) {
            ids = Buildins.function().listTransform(res, (item) -> item.userWaring.id); 
            userWaringEntityService.batchDelete(ids);
        } else {
        } 

        return ;
    } 

}
