package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B5D19BC3EC66A93E51CA2328B3A4E81D; 
import com.defaulttenant.soundbridges.repository.PersonalMaterials_xsrbk_20260202CustomizeServiceMapper; 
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
public class PersonalMaterials_xsrbk_20260202CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private PersonalMaterials_xsrbk_20260202CustomizeServiceMapper personalMaterials_xsrbk_20260202CustomizeServiceMapper;

    public Map<String, List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>> personalMaterials_xsrbk_20260202() {
        LambdaParamWrapper<List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>> materialOneList = new LambdaParamWrapper<>(new ArrayList<>());
        List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684> newList = new ArrayList<>();
        List<Long> idList = new ArrayList<>();
        LambdaParamWrapper<List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>> two = new LambdaParamWrapper<>(new ArrayList<>());
        LambdaParamWrapper<List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>> three = new LambdaParamWrapper<>(new ArrayList<>());
        Map<String, List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>> result = new HashMap<>();
        materialOneList.param = personalMaterials_xsrbk_20260202CustomizeServiceMapper.getSql1(); 
        newList = personalMaterials_xsrbk_20260202CustomizeServiceMapper.getSql2(); 
        Buildins.function().addAll(newList, personalMaterials_xsrbk_20260202CustomizeServiceMapper.getSql3());
        two.param = Buildins.function().listSort(Buildins.function().listSlice(newList, 0L, 50L), (item) -> Buildins.function().newWithInitiation(new AnonymousStructure_B5D19BC3EC66A93E51CA2328B3A4E81D(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item.content_length; 
} )); 
        three.param = Buildins.function().listSlice(newList, 50L, 150L); 
        result = Buildins.function().newWithInitiation(new HashMap<String, List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>>(), _map1 -> {
    _map1.put("materialOne", materialOneList.param);
    _map1.put("materialTwo", two.param);
    _map1.put("materialThree", three.param);
} ); 
        return result;
    } 

}
