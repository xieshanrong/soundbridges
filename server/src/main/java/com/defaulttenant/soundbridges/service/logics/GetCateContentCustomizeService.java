package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A4C474E2E38AB78FD105F6A3C1EFA1EB; 
import com.defaulttenant.soundbridges.repository.GetCateContentCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCateContentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCateContentCustomizeServiceMapper getCateContentCustomizeServiceMapper;

    public List<AnonymousStructure_A4C474E2E38AB78FD105F6A3C1EFA1EB> getCateContent(Long id) {
        List<AnonymousStructure_A4C474E2E38AB78FD105F6A3C1EFA1EB> result = new ArrayList<>();
        result = Buildins.function().listTransform(getCateContentCustomizeServiceMapper.getAnonymousStructure_A93B1AE06DE176675E861B65F79B9E00(id, GlobalContext.getSessionVariable().currentUser), (item) -> item.materialDetail); 
        return result;
    } 

}
