package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundGeneralModelEntity; 
import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity; 
import com.defaulttenant.soundbridges.repository.GetUserModal1CustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetUserModal1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetUserModal1CustomizeServiceMapper getUserModal1CustomizeServiceMapper;

    public UserModelSetEntity getUserModal1() {
        String currentUserId = "";
        List<UserModelSetEntity> userModalList = new ArrayList<>();
        LambdaParamWrapper<List<SoundGeneralModelEntity>> modalList = new LambdaParamWrapper<>(new ArrayList<>());
        UserModelSetEntity result = new UserModelSetEntity();
        currentUserId = GlobalContext.getSessionVariable().currentUser.userId; 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getUserModal接口userId：")).append(Buildins.function().toString(currentUserId)).toString()));
        userModalList = Buildins.function().listTransform(getUserModal1CustomizeServiceMapper.getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(currentUserId), (item) -> item.userModelSet); 
        if ((Buildins.function().length(userModalList).compareTo(0L) > 0)) {
            result = Buildins.function().listHead(userModalList); 
            result.isPersonalModel = true; 
        } else {
            modalList.param = Buildins.function().listTransform(getUserModal1CustomizeServiceMapper.getAnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6(), (item) -> item.soundGeneralModel); 
            if ((Buildins.function().length(modalList.param).compareTo(0L) > 0)) {
                result = Buildins.function().newWithInitiation(new UserModelSetEntity(), _bean1 -> {
    _bean1.modelId = Buildins.function().listHead(modalList.param).modelId; 
    _bean1.isPersonalModel = false; 
} ); 
            } else {
            } 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getUserModal回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
