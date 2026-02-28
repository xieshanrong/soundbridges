package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB; 
import com.defaulttenant.soundbridges.repository.LoadQuickContentSelect_Co_1QuickCateCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadQuickContentSelect_Co_1QuickCateCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadQuickContentSelect_Co_1QuickCateCustomizeServiceMapper loadQuickContentSelect_Co_1QuickCateCustomizeServiceMapper;

    public AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB loadQuickContentSelect_Co_1QuickCate(Long page, Long size) {
        AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB result = new AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB();
        result = Buildins.function().createListPage(loadQuickContentSelect_Co_1QuickCateCustomizeServiceMapper.getAnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D(page, size), loadQuickContentSelect_Co_1QuickCateCustomizeServiceMapper.countAnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D(page, size).intValue(), AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB.class); 
        return result;
    } 

}
