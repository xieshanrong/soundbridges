package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DD54CC90DEC36075580F1645F71B1EC0; 
import com.defaulttenant.soundbridges.repository.GetSoundMaterialConfigListCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetSoundMaterialConfigListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetSoundMaterialConfigListCustomizeServiceMapper getSoundMaterialConfigListCustomizeServiceMapper;

    public List<AnonymousStructure_DD54CC90DEC36075580F1645F71B1EC0> getSoundMaterialConfigList() {
        List<AnonymousStructure_DD54CC90DEC36075580F1645F71B1EC0> list = new ArrayList<>();
        List<AnonymousStructure_DD54CC90DEC36075580F1645F71B1EC0> result = new ArrayList<>();
        list = Buildins.function().listTransform(getSoundMaterialConfigListCustomizeServiceMapper.getAnonymousStructure_C067A2BE19F6A1B1309401AF5DCCE4EC(), (item) -> item.soundMaterialConfig); 
        result = list; 
        return result;
    } 

}
