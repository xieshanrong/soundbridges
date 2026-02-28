package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_40B933B91721EF3FF2A40365B06DB74E; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F; 
import com.defaulttenant.soundbridges.repository.GetMaterialExportCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetMaterialExportCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetMaterialExportCustomizeServiceMapper getMaterialExportCustomizeServiceMapper;

    public List<AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F> getMaterialExport(MaterTypeEnum categoty) {
        List<AnonymousStructure_40B933B91721EF3FF2A40365B06DB74E> variable1 = new ArrayList<>();
        AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F variable2 = new AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F();
        List<AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F> result = new ArrayList<>();
        variable1 = getMaterialExportCustomizeServiceMapper.getAnonymousStructure_40B933B91721EF3FF2A40365B06DB74E(categoty); 
        if (Buildins.function().hasValue(variable1)) {
            for (Long index = 0L; index < variable1.size(); index++) {
                LambdaParamWrapper<AnonymousStructure_40B933B91721EF3FF2A40365B06DB74E> item = new LambdaParamWrapper<>(variable1.get(index.intValue()));
                variable2 = Buildins.function().newWithInitiation(new AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F(), _bean1 -> {
    _bean1.pinyin = item.param.materialDetail.pinyin; 
    _bean1.materialName = item.param.readingMaterialCategory.materialName; 
    _bean1.content = item.param.materialDetail.content; 
} ); 
                Buildins.function().add(result, variable2);
            } 

        } else {
        } 

        return result;
    } 

}
