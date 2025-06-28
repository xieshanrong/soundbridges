package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_47C167E7217746A55100F50A57F637C0; 
import com.defaulttenant.soundbridges.repository.LCAPGetUnderlingUserNameByUserIdCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LCAPGetUnderlingUserNameByUserIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetUnderlingUserNameByUserIdCustomizeServiceMapper lCAPGetUnderlingUserNameByUserIdCustomizeServiceMapper;

    public List<String> lCAPGetUnderlingUserNameByUserId() {
        List<AnonymousStructure_47C167E7217746A55100F50A57F637C0> search = new ArrayList<>();
        List<String> result = new ArrayList<>();
        if (CommonFunctionUtil.hasValue(GlobalContext.getSessionVariable().currentUser.userId)) {
            search = lCAPGetUnderlingUserNameByUserIdCustomizeServiceMapper.getAnonymousStructure_47C167E7217746A55100F50A57F637C0(GlobalContext.getSessionVariable().currentUser); 
            if (CommonFunctionUtil.hasValue(search)) {
                result = CommonFunctionUtil.listTransform(search, (item) -> item.lCAPUser.userName); 
            } else {
                result = CommonFunctionUtil.New(List.class); 
            } 

            CommonFunctionUtil.add(result, GlobalContext.getSessionVariable().currentUser.userName);
        } else {
            result = CommonFunctionUtil.New(List.class); 
        } 

        return result;
    } 

}
