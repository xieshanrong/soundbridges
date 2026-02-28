package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6F63874E5254098CE6BE239F4764C933; 
import com.defaulttenant.soundbridges.repository.GetReadingCategoryCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetReadingCategoryCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetReadingCategoryCustomizeServiceMapper getReadingCategoryCustomizeServiceMapper;

    public String getReadingCategory(Long id) {
        List<AnonymousStructure_6F63874E5254098CE6BE239F4764C933> list = new ArrayList<>();
        ReadingMaterialCategoryEntity str = new ReadingMaterialCategoryEntity();
        String result = "";
        list = getReadingCategoryCustomizeServiceMapper.getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(id); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            str = Buildins.function().listHead(list).readingMaterialCategory; 
            if ((((Buildins.function().hasValue(str.createUserId) && (Buildins.function().equals(str.createUserId, GlobalContext.getSessionVariable().currentUser.userId))) || (!Buildins.function().hasValue(str.createUserId))) && Buildins.function().hasValue(str.materialName))) {
                result = str.materialName; 
            } else {
            } 

        } else {
        } 

        return result;
    } 

}
