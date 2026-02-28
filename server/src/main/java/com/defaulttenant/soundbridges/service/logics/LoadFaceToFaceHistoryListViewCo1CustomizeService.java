package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B47A2AD2CAB35F1070B6CBCCC0FFBC4B; 
import com.defaulttenant.soundbridges.repository.LoadFaceToFaceHistoryListViewCo1CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadFaceToFaceHistoryListViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadFaceToFaceHistoryListViewCo1CustomizeServiceMapper loadFaceToFaceHistoryListViewCo1CustomizeServiceMapper;

    public AnonymousStructure_B47A2AD2CAB35F1070B6CBCCC0FFBC4B loadFaceToFaceHistoryListViewCo1(Long page, Long size) {
        AnonymousStructure_B47A2AD2CAB35F1070B6CBCCC0FFBC4B result = new AnonymousStructure_B47A2AD2CAB35F1070B6CBCCC0FFBC4B();
        result = Buildins.function().createListPage(loadFaceToFaceHistoryListViewCo1CustomizeServiceMapper.getAnonymousStructure_855F2DE2E247981BC4E40EC484578318(page, size), loadFaceToFaceHistoryListViewCo1CustomizeServiceMapper.countAnonymousStructure_855F2DE2E247981BC4E40EC484578318(page, size).intValue(), AnonymousStructure_B47A2AD2CAB35F1070B6CBCCC0FFBC4B.class); 
        return result;
    } 

}
