package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0481B806CBDD1EED1F21958553624279; 
import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.ApiReturnOfTextCheckStructure; 
import com.defaulttenant.soundbridges.repository.UpdateMaterialDetailCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.MaterialDetailEntityService; 
import com.defaulttenant.soundbridges.service.entities.MaterialRecordFrequencyEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UpdateMaterialDetailCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private TextCheckCustomizeService textCheckCustomizeService;

    @Autowired
    private UpdateMaterialDetailCustomizeServiceMapper updateMaterialDetailCustomizeServiceMapper;

    @Autowired
    private MaterialRecordFrequencyEntityService materialRecordFrequencyEntityService;

    @Autowired
    private MaterialDetailEntityService materialDetailEntityService;

    public Long updateMaterialDetail(String name, Long id) {
        LambdaParamWrapper<String> nameWrapper = new LambdaParamWrapper<>(name);
        LambdaParamWrapper<Long> idWrapper = new LambdaParamWrapper<>(id);
        MaterialDetailEntity variable1 = new MaterialDetailEntity();
        List<AnonymousStructure_0481B806CBDD1EED1F21958553624279> red = new ArrayList<>();
        List<Long> rIds = new ArrayList<>();
        ApiReturnOfTextCheckStructure res1 = new ApiReturnOfTextCheckStructure();
        Long result = 0L;
        res1 = textCheckCustomizeService.textCheck(nameWrapper.param); 
        if ((Buildins.function().notEquals(res1.rspdata.conclusionType, 1L))) {
            if ((Buildins.function().equals(res1.rspdata.conclusionType, 4L))) {
                result = 511L; 
            } else {
                result = 411L; 
            } 

            return result;
        } else {
        } 

        red = updateMaterialDetailCustomizeServiceMapper.getAnonymousStructure_0481B806CBDD1EED1F21958553624279(idWrapper.param); 
        if ((Buildins.function().length(red).compareTo(0L) > 0)) {
            for (Long index = 0L; index < red.size(); index++) {
                AnonymousStructure_0481B806CBDD1EED1F21958553624279 item = red.get(index.intValue());
                Buildins.function().add(rIds, item.materialRecordFrequency.id);
            } 

            materialRecordFrequencyEntityService.batchDelete(rIds);
        } else {
        } 

        variable1 = materialDetailEntityService.update(Buildins.function().newWithInitiation(new MaterialDetailEntity(), _bean1 -> {
    _bean1.content = nameWrapper.param; 
    _bean1.id = idWrapper.param; 
} ), Arrays.asList("id", "content")); 
        if (Buildins.function().hasValue(variable1.id)) {
            result = 1L; 
        } else {
            result = 0L; 
        } 

        return result;
    } 

}
