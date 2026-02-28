package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_279C1AEEDA0C490346FA706DDA71E9E9; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F; 
import com.defaulttenant.soundbridges.repository.GetNnoveListCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetNnoveListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetNnoveListCustomizeServiceMapper getNnoveListCustomizeServiceMapper;

    public List<AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F> getNnoveList() {
        List<AnonymousStructure_279C1AEEDA0C490346FA706DDA71E9E9> variable1 = new ArrayList<>();
        AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F variable2 = new AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F();
        List<AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F> result = new ArrayList<>();
        variable1 = getNnoveListCustomizeServiceMapper.getAnonymousStructure_279C1AEEDA0C490346FA706DDA71E9E9(); 
        if (Buildins.function().hasValue(variable1)) {
            for (Long index = 0L; index < variable1.size(); index++) {
                LambdaParamWrapper<AnonymousStructure_279C1AEEDA0C490346FA706DDA71E9E9> item = new LambdaParamWrapper<>(variable1.get(index.intValue()));
                variable2 = Buildins.function().newWithInitiation(new AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F(), _bean1 -> {
    _bean1.materialName = item.param.novelChapters.chapterName; 
    _bean1.content = item.param.novelContent.content; 
    _bean1.pinyin = item.param.novelContent.pinyin; 
} ); 
                Buildins.function().add(result, variable2);
            } 

        } else {
        } 

        return result;
    } 

}
