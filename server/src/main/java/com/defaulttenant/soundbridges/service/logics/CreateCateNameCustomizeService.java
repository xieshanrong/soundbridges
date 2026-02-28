package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6F63874E5254098CE6BE239F4764C933; 
import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.ApiReturnOfTextCheckStructure; 
import com.defaulttenant.soundbridges.repository.CreateCateNameCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.ReadingMaterialCategoryEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateCateNameCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private TextCheckCustomizeService textCheckCustomizeService;

    @Autowired
    private CreateCateNameCustomizeServiceMapper createCateNameCustomizeServiceMapper;

    @Autowired
    private ReadingMaterialCategoryEntityService readingMaterialCategoryEntityService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    public Long createCateName(String name) {
        LambdaParamWrapper<String> nameWrapper = new LambdaParamWrapper<>(name);
        ReadingMaterialCategoryEntity res = new ReadingMaterialCategoryEntity();
        List<AnonymousStructure_6F63874E5254098CE6BE239F4764C933> list = new ArrayList<>();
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

        list = createCateNameCustomizeServiceMapper.getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(GlobalContext.getSessionVariable().currentUser); 
        if ((Buildins.function().length(list).compareTo(20L) >= 0)) {
            result = null; 
        } else {
            res = readingMaterialCategoryEntityService.create(Buildins.function().newWithInitiation(new ReadingMaterialCategoryEntity(), _bean1 -> {
    _bean1.materialName = nameWrapper.param; 
    _bean1.createUserId = GlobalContext.getSessionVariable().currentUser.userId; 
    _bean1.category = MaterTypeEnum.FIELD_6; 
    _bean1.cover3 = naslConfigurationComponent.getCustomConfig("img3BymySelf"); 
    _bean1.cover1 = naslConfigurationComponent.getCustomConfig("img1BymySelf"); 
} )); 
            result = Buildins.function().clone(res.id); 
        } 

        return result;
    } 

}
