package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_327A5566C2427BF398E17DC98C1E2844; 
import com.defaulttenant.soundbridges.repository.GetCateNearReadCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCateNearReadCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCateNearReadCustomizeServiceMapper getCateNearReadCustomizeServiceMapper;

    public Long getCateNearRead(Long cId) {
        List<AnonymousStructure_327A5566C2427BF398E17DC98C1E2844> list = new ArrayList<>();
        MaterialDetailEntity obj = new MaterialDetailEntity();
        Long result = 0L;
        list = getCateNearReadCustomizeServiceMapper.getAnonymousStructure_327A5566C2427BF398E17DC98C1E2844(GlobalContext.getSessionVariable().currentUser, cId); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            obj = Buildins.function().listHead(list).materialDetail; 
            result = obj.id; 
        } else {
            result = null; 
        } 

        return result;
    } 

}
