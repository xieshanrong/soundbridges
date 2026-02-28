package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.LCAPPermissionAndResourceStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5E9BCEF93149FA45278A5CE509022007; 
import com.defaulttenant.soundbridges.repository.LCAPGetPermissionResourceRelatedCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetPermissionResourceRelatedCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetPermissionResourceRelatedCustomizeServiceMapper lCAPGetPermissionResourceRelatedCustomizeServiceMapper;

    public List<LCAPPermissionAndResourceStructure> lCAPGetPermissionResourceRelated(Long permissinId) {
        List<AnonymousStructure_5E9BCEF93149FA45278A5CE509022007> search = new ArrayList<>();
        List<LCAPPermissionAndResourceStructure> result = new ArrayList<>();
        if (Buildins.function().hasValue(permissinId)) {
            search = lCAPGetPermissionResourceRelatedCustomizeServiceMapper.getAnonymousStructure_5E9BCEF93149FA45278A5CE509022007(permissinId); 
            result = Buildins.function().listTransform(search, (item) -> Buildins.function().newWithInitiation(new LCAPPermissionAndResourceStructure(), _bean1 -> {
    _bean1.text = new StringBuilder().append(Buildins.function().toString(item.lCAPResource.description)).append(Buildins.function().toString("（")).append(Buildins.function().toString(item.lCAPResource.name)).append(Buildins.function().toString("）")).toString(); 
    _bean1.value = item.lCAPResource.id; 
} )); 
        } else {
            result = Buildins.function().New(List.class); 
        } 

        return result;
    } 

}
