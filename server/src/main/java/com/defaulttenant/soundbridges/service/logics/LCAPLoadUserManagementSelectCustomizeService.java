package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E; 
import com.defaulttenant.soundbridges.repository.LCAPLoadUserManagementSelectCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPLoadUserManagementSelectCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoadUserManagementSelectCustomizeServiceMapper lCAPLoadUserManagementSelectCustomizeServiceMapper;

    public AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E lCAPLoadUserManagementSelect(Long page, Long size, String userId, String name) {
        AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E result = new AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E();
        if (Buildins.function().hasValue(userId)) {
            result = Buildins.function().createListPage(lCAPLoadUserManagementSelectCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(page, size, name, userId), lCAPLoadUserManagementSelectCustomizeServiceMapper.countAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(page, size, name, userId).intValue(), AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E.class); 
        } else {
            result = Buildins.function().createListPage(lCAPLoadUserManagementSelectCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C1(page, size, name), lCAPLoadUserManagementSelectCustomizeServiceMapper.countAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C1(page, size, name).intValue(), AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E.class); 
        } 

        return result;
    } 

}
