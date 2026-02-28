package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.LCAPPermissionAndResourceStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_755C4BB2E990BE4BACD3C49B96FE0DA6; 
import com.defaulttenant.soundbridges.repository.LCAPGetPermissionResourseNotRelatedCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetPermissionResourseNotRelatedCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetPermissionResourceRelatedCustomizeService lCAPGetPermissionResourceRelatedCustomizeService;

    @Autowired
    private LCAPGetPermissionResourseNotRelatedCustomizeServiceMapper lCAPGetPermissionResourseNotRelatedCustomizeServiceMapper;

    public List<LCAPPermissionAndResourceStructure> lCAPGetPermissionResourseNotRelated(Long permissionId) {
        List<Long> relatedResourceId = new ArrayList<>();
        List<AnonymousStructure_755C4BB2E990BE4BACD3C49B96FE0DA6> notRelatedResource = new ArrayList<>();
        List<LCAPPermissionAndResourceStructure> relatedResource = new ArrayList<>();
        List<LCAPPermissionAndResourceStructure> result = new ArrayList<>();
        relatedResource = lCAPGetPermissionResourceRelatedCustomizeService.lCAPGetPermissionResourceRelated(permissionId); 
        if (Buildins.function().hasValue(relatedResource)) {
            relatedResourceId = Buildins.function().listTransform(relatedResource, (item) -> item.value); 
        } else {
            relatedResourceId = Buildins.function().New(List.class); 
        } 

        notRelatedResource = lCAPGetPermissionResourseNotRelatedCustomizeServiceMapper.getAnonymousStructure_755C4BB2E990BE4BACD3C49B96FE0DA6(relatedResourceId); 
        result = Buildins.function().listTransform(notRelatedResource, (item) -> Buildins.function().newWithInitiation(new LCAPPermissionAndResourceStructure(), _bean1 -> {
    _bean1.text = new StringBuilder().append(Buildins.function().toString(item.lCAPResource.description)).append(Buildins.function().toString("（")).append(Buildins.function().toString(item.lCAPResource.name)).append(Buildins.function().toString("）")).toString(); 
    _bean1.value = item.lCAPResource.id; 
} )); 
        return result;
    } 

}
