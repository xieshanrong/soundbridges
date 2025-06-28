package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_47C167E7217746A55100F50A57F637C0; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.repository.LCAPGetUserByUserIdsCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LCAPGetUserByUserIdsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetUserByUserIdsCustomizeServiceMapper lCAPGetUserByUserIdsCustomizeServiceMapper;

    public List<LCAPUser> lCAPGetUserByUserIds(List<String> userIds) {
        List<AnonymousStructure_47C167E7217746A55100F50A57F637C0> search = new ArrayList<>();
        List<LCAPUser> result = new ArrayList<>();
        if (CommonFunctionUtil.hasValue(userIds)) {
            search = lCAPGetUserByUserIdsCustomizeServiceMapper.getAnonymousStructure_47C167E7217746A55100F50A57F637C0(userIds); 
            if (CommonFunctionUtil.hasValue(search)) {
                result = CommonFunctionUtil.listTransform(search, (item) -> item.lCAPUser); 
            } else {
                result = CommonFunctionUtil.New(List.class); 
            } 

        } else {
            result = CommonFunctionUtil.New(List.class); 
        } 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用LCAPGetUserByUserIds：")).append(CommonFunctionUtil.toString(result)).toString()));
        return result;
    } 

}
