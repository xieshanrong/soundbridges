package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.LCAPGetResourceResultStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_04D97651AC6C67777329E3E102287FC7; 
import com.defaulttenant.soundbridges.repository.LCAPGetUserResourcesCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetUserResourcesCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetUserResourcesCustomizeServiceMapper lCAPGetUserResourcesCustomizeServiceMapper;

    public List<LCAPGetResourceResultStructure> lCAPGetUserResources(String userId) {
        List<AnonymousStructure_04D97651AC6C67777329E3E102287FC7> search = new ArrayList<>();
        List<LCAPGetResourceResultStructure> result = new ArrayList<>();
        if (Buildins.function().hasValue(userId)) {
            search = lCAPGetUserResourcesCustomizeServiceMapper.getAnonymousStructure_04D97651AC6C67777329E3E102287FC7(userId); 
            result = Buildins.function().listTransform(search, (item) -> Buildins.function().newWithInitiation(new LCAPGetResourceResultStructure(), _bean1 -> {
    _bean1.resourceValue = item.lCAPResource.name; 
    _bean1.resourceType = item.lCAPResource.type; 
} )); 
            result = Buildins.function().listDistinctBy(result, Buildins.function().newWithInitiation(new ArrayList<>(), _list1 -> {
    _list1.add((item) -> item.resourceValue);
} )); 
        } else {
            result = Buildins.function().New(List.class); 
        } 

        return result;
    } 

}
