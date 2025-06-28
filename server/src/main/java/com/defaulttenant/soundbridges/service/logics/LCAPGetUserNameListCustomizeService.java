package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_47C167E7217746A55100F50A57F637C0; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.LCAPGetUserNameListCustomizeServiceMapper; 

@Service
public class LCAPGetUserNameListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetUserNameListCustomizeServiceMapper lCAPGetUserNameListCustomizeServiceMapper;

    public List<String> lCAPGetUserNameList(String userName) {
        List<AnonymousStructure_47C167E7217746A55100F50A57F637C0> search = new ArrayList<>();
        List<String> result = new ArrayList<>();
        search = lCAPGetUserNameListCustomizeServiceMapper.getAnonymousStructure_47C167E7217746A55100F50A57F637C0(); 
        if (CommonFunctionUtil.hasValue(search)) {
            result = CommonFunctionUtil.listTransform(search, (item) -> item.lCAPUser.userName); 
        } else {
            result = CommonFunctionUtil.New(List.class); 
        } 

        result = CommonFunctionUtil.listTransform(result, (item) -> CommonFunctionUtil.toLower(item)); 
        if (CommonFunctionUtil.hasValue(userName)) {
            if (CommonFunctionUtil.contains(result, CommonFunctionUtil.toLower(userName))) {
                CommonFunctionUtil.add(result, userName);
            } else {
            } 

        } else {
        } 

        CommonFunctionUtil.listDistinct(result);
        return result;
    } 

}
