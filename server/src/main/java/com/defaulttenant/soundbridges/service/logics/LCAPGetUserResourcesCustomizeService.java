package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B202841ADEE061731D68863F55003B0E; 
import com.defaulttenant.soundbridges.repository.LCAPGetUserResourcesCustomizeServiceMapper; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.domain.structure.LCAPGetResourceResultStructure; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LCAPGetUserResourcesCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetUserResourcesCustomizeServiceMapper lCAPGetUserResourcesCustomizeServiceMapper;

    public List<LCAPGetResourceResultStructure> lCAPGetUserResources(String userId) {
        List<AnonymousStructure_B202841ADEE061731D68863F55003B0E> search = new ArrayList<>();
        List<LCAPGetResourceResultStructure> result = new ArrayList<>();
        if (CommonFunctionUtil.hasValue(userId)) {
            search = lCAPGetUserResourcesCustomizeServiceMapper.getAnonymousStructure_B202841ADEE061731D68863F55003B0E(userId); 
            result = CommonFunctionUtil.listTransform(search, (item) -> CommonFunctionUtil.newWithInitiation(new LCAPGetResourceResultStructure(), _bean1 -> {
    _bean1.resourceValue = item.lCAPResource.name; 
    _bean1.resourceType = item.lCAPResource.type; 
} )); 
            result = CommonFunctionUtil.listDistinctBy(result, CommonFunctionUtil.newWithInitiation(new ArrayList<>(), _list1 -> {
    _list1.add((item) -> item.resourceValue);
} )); 
        } else {
            result = CommonFunctionUtil.New(List.class); 
        } 

        return result;
    } 

}
