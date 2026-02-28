package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity; 
import com.defaulttenant.soundbridges.repository.GetUserModelByIdCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetUserModelByIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetUserModelByIdCustomizeServiceMapper getUserModelByIdCustomizeServiceMapper;

    public List<UserModelSetEntity> getUserModelById(UserModelSetEntity userModel) {
        List<UserModelSetEntity> result = new ArrayList<>();
        if ((Buildins.function().hasValue(userModel) && Buildins.function().hasValue(userModel.userId))) {
            result = Buildins.function().listTransform(getUserModelByIdCustomizeServiceMapper.getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(userModel), (item) -> item.userModelSet); 
        } else {
        } 

        return result;
    } 

}
