package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF; 
import com.defaulttenant.soundbridges.repository.DelQuickConCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.QuickCateContentEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DelQuickConCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DelQuickConCustomizeServiceMapper delQuickConCustomizeServiceMapper;

    @Autowired
    private QuickCateContentEntityService quickCateContentEntityService;

    public Boolean delQuickCon(Long id, Long cId) {
        List<AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D> list1 = new ArrayList<>();
        List<AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF> list = new ArrayList<>();
        Boolean result = false;
        list1 = delQuickConCustomizeServiceMapper.getAnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D(GlobalContext.getSessionVariable().currentUser, cId); 
        if ((Buildins.function().length(list1).compareTo(0L) > 0)) {
            if ((Buildins.function().equals(Buildins.function().length(list1), 1L))) {
                list = delQuickConCustomizeServiceMapper.getAnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF(cId); 
                if ((Buildins.function().equals(Buildins.function().length(list), 1L))) {
                    result = false; 
                } else {
                    quickCateContentEntityService.delete(id);
                    result = true; 
                } 

            } else {
                quickCateContentEntityService.delete(id);
                result = true; 
            } 

        } else {
            result = false; 
        } 

        return result;
    } 

}
