package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.repository.LCAPGetPermissionResourceRelatedCustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.LCAPPermissionAndResourceStructure; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_53CA2F6F6A03F8C3D4CDE3AA6CF7AE9C; 

@Service
public class LCAPGetPermissionResourceRelatedCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetPermissionResourceRelatedCustomizeServiceMapper lCAPGetPermissionResourceRelatedCustomizeServiceMapper;

    public List<LCAPPermissionAndResourceStructure> lCAPGetPermissionResourceRelated(Long permissinId) {
        List<AnonymousStructure_53CA2F6F6A03F8C3D4CDE3AA6CF7AE9C> search = new ArrayList<>();
        List<LCAPPermissionAndResourceStructure> result = new ArrayList<>();
        if (CommonFunctionUtil.hasValue(permissinId)) {
            search = lCAPGetPermissionResourceRelatedCustomizeServiceMapper.getAnonymousStructure_53CA2F6F6A03F8C3D4CDE3AA6CF7AE9C(permissinId); 
            result = CommonFunctionUtil.listTransform(search, (item) -> CommonFunctionUtil.newWithInitiation(new LCAPPermissionAndResourceStructure(), _bean1 -> {
    _bean1.text = new StringBuilder().append(CommonFunctionUtil.toString(item.lCAPResource.description)).append(CommonFunctionUtil.toString("（")).append(CommonFunctionUtil.toString(item.lCAPResource.name)).append(CommonFunctionUtil.toString("）")).toString(); 
    _bean1.value = item.lCAPResource.id; 
} )); 
        } else {
            result = CommonFunctionUtil.New(List.class); 
        } 

        return result;
    } 

}
