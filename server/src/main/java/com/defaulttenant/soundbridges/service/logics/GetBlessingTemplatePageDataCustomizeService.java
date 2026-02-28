package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2; 
import com.defaulttenant.soundbridges.repository.GetBlessingTemplatePageDataCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetBlessingTemplatePageDataCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetBlessingTemplatePageDataCustomizeServiceMapper getBlessingTemplatePageDataCustomizeServiceMapper;

    public AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2 getBlessingTemplatePageData(Long page, Long size) {
        AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2 result = new AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2();
        result = Buildins.function().createListPage(getBlessingTemplatePageDataCustomizeServiceMapper.getAnonymousStructure_310432043DFE8BC77AECF00797773AB6(page, size), getBlessingTemplatePageDataCustomizeServiceMapper.countAnonymousStructure_310432043DFE8BC77AECF00797773AB6(page, size).intValue(), AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2.class); 
        return result;
    } 

}
