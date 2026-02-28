package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719; 
import com.defaulttenant.soundbridges.repository.GetCateListCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCateListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCateListCustomizeServiceMapper getCateListCustomizeServiceMapper;

    public List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> getCateList(MaterTypeEnum category) {
        String userId = "";
        List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> result = new ArrayList<>();
        if (Buildins.function().hasValue(category)) {
            if ((Buildins.function().equals(category, MaterTypeEnum.FIELD_6))) {
                userId = GlobalContext.getSessionVariable().currentUser.userId; 
                result = getCateListCustomizeServiceMapper.getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719(category, userId); 
            } else {
                result = getCateListCustomizeServiceMapper.getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D7191(category); 
            } 

        } else {
            result = getCateListCustomizeServiceMapper.getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D7192(); 
        } 

        return result;
    } 

}
