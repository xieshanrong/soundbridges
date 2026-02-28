package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_229BBBAF8D02D359C8478E7416ACCEA4; 
import com.defaulttenant.soundbridges.repository.LoadDashboardSelectCo8FunctionIdConfigCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadDashboardSelectCo8FunctionIdConfigCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadDashboardSelectCo8FunctionIdConfigCustomizeServiceMapper loadDashboardSelectCo8FunctionIdConfigCustomizeServiceMapper;

    public AnonymousStructure_229BBBAF8D02D359C8478E7416ACCEA4 loadDashboardSelectCo8FunctionIdConfig(Long page, Long size) {
        AnonymousStructure_229BBBAF8D02D359C8478E7416ACCEA4 result = new AnonymousStructure_229BBBAF8D02D359C8478E7416ACCEA4();
        result = Buildins.function().createListPage(loadDashboardSelectCo8FunctionIdConfigCustomizeServiceMapper.getAnonymousStructure_1392EE34756A65CE34E6937EC6676E39(page, size), loadDashboardSelectCo8FunctionIdConfigCustomizeServiceMapper.countAnonymousStructure_1392EE34756A65CE34E6937EC6676E39(page, size).intValue(), AnonymousStructure_229BBBAF8D02D359C8478E7416ACCEA4.class); 
        return result;
    } 

}
