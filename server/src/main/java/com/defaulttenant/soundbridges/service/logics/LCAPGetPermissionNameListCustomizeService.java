package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.repository.LCAPGetPermissionNameListCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LCAPGetPermissionNameListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetPermissionNameListCustomizeServiceMapper lCAPGetPermissionNameListCustomizeServiceMapper;

    public List<String> lCAPGetPermissionNameList(String permissionName) {
        List<AnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD> search = new ArrayList<>();
        List<String> result = new ArrayList<>();
        search = lCAPGetPermissionNameListCustomizeServiceMapper.getAnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD(); 
        if (CommonFunctionUtil.hasValue(search)) {
            result = CommonFunctionUtil.listTransform(search, (item) -> item.lCAPPermission.name); 
        } else {
            result = CommonFunctionUtil.New(List.class); 
        } 

        result = CommonFunctionUtil.listTransform(result, (item) -> CommonFunctionUtil.toLower(item)); 
        if (CommonFunctionUtil.hasValue(permissionName)) {
            if (CommonFunctionUtil.contains(result, CommonFunctionUtil.toLower(permissionName))) {
                CommonFunctionUtil.add(result, permissionName);
            } else {
            } 

        } else {
        } 

        CommonFunctionUtil.listDistinct(result);
        return result;
    } 

}
