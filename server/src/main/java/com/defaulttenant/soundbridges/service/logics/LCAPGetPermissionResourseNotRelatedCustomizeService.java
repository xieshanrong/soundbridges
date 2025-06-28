package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.LCAPPermissionAndResourceStructure; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_755C4BB2E990BE4BACD3C49B96FE0DA6; 
import com.defaulttenant.soundbridges.repository.LCAPGetPermissionResourseNotRelatedCustomizeServiceMapper; 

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
        if (CommonFunctionUtil.hasValue(relatedResource)) {
            relatedResourceId = CommonFunctionUtil.listTransform(relatedResource, (item) -> item.value); 
        } else {
            relatedResourceId = CommonFunctionUtil.New(List.class); 
        } 

        notRelatedResource = lCAPGetPermissionResourseNotRelatedCustomizeServiceMapper.getAnonymousStructure_755C4BB2E990BE4BACD3C49B96FE0DA6(relatedResourceId); 
        result = CommonFunctionUtil.listTransform(notRelatedResource, (item) -> CommonFunctionUtil.newWithInitiation(new LCAPPermissionAndResourceStructure(), _bean1 -> {
    _bean1.text = new StringBuilder().append(CommonFunctionUtil.toString(item.lCAPResource.description)).append(CommonFunctionUtil.toString("（")).append(CommonFunctionUtil.toString(item.lCAPResource.name)).append(CommonFunctionUtil.toString("）")).toString(); 
    _bean1.value = item.lCAPResource.id; 
} )); 
        return result;
    } 

}
