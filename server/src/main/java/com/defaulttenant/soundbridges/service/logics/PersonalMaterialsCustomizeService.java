package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B5D19BC3EC66A93E51CA2328B3A4E81D; 
import com.defaulttenant.soundbridges.repository.PersonalMaterialsCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class PersonalMaterialsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private PersonalMaterialsCustomizeServiceMapper personalMaterialsCustomizeServiceMapper;

    public Map<String, List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>> personalMaterials() {
        LambdaParamWrapper<List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>> materialOneList = new LambdaParamWrapper<>(new ArrayList<>());
        List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684> newList = new ArrayList<>();
        List<Long> idList = new ArrayList<>();
        LambdaParamWrapper<List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>> two = new LambdaParamWrapper<>(new ArrayList<>());
        LambdaParamWrapper<List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>> three = new LambdaParamWrapper<>(new ArrayList<>());
        List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684> randomList = new ArrayList<>();
        Map<String, List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>> result = new HashMap<>();
        materialOneList.param = personalMaterialsCustomizeServiceMapper.getSql1(); 
        newList = personalMaterialsCustomizeServiceMapper.getSql2(); 
        randomList = personalMaterialsCustomizeServiceMapper.getSql3(); 
        Buildins.function().addAll(newList, Buildins.function().listSort(Buildins.function().listSlice(randomList, 0L, 42L), (item) -> Buildins.function().newWithInitiation(new AnonymousStructure_B5D19BC3EC66A93E51CA2328B3A4E81D(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item.content_length; 
} )));
        two.param = newList; 
        three.param = Buildins.function().listSlice(randomList, 50L, 150L); 
        result = Buildins.function().newWithInitiation(new HashMap<String, List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>>(), _map1 -> {
    _map1.put("materialOne", materialOneList.param);
    _map1.put("materialTwo", two.param);
    _map1.put("materialThree", three.param);
} ); 
        return result;
    } 

}
