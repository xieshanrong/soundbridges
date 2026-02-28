package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895; 
import com.defaulttenant.soundbridges.repository.LCAPGetPermissionNameListCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetPermissionNameListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetPermissionNameListCustomizeServiceMapper lCAPGetPermissionNameListCustomizeServiceMapper;

    public List<String> lCAPGetPermissionNameList(String permissionName) {
        List<AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895> search = new ArrayList<>();
        List<String> result = new ArrayList<>();
        search = lCAPGetPermissionNameListCustomizeServiceMapper.getAnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895(); 
        if (Buildins.function().hasValue(search)) {
            result = Buildins.function().listTransform(search, (item) -> item.lCAPPermission.name); 
        } else {
            result = Buildins.function().New(List.class); 
        } 

        result = Buildins.function().listTransform(result, (item) -> Buildins.function().toLower(item)); 
        if (Buildins.function().hasValue(permissionName)) {
            if (Buildins.function().contains(result, Buildins.function().toLower(permissionName))) {
                Buildins.function().add(result, permissionName);
            } else {
            } 

        } else {
        } 

        Buildins.function().listDistinct(result);
        return result;
    } 

}
