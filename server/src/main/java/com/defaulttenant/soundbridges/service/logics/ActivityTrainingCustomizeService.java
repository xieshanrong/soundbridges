package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.defaulttenant.soundbridges.repository.ActivityTrainingCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserModelSetEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ActivityTrainingCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ActivityTrainingCustomizeServiceMapper activityTrainingCustomizeServiceMapper;

    @Autowired
    private UserModelSetEntityService userModelSetEntityService;

    @Autowired
    private StartTrainingCustomizeService startTrainingCustomizeService;

    public void activityTraining(String userid) {
        LambdaParamWrapper<String> useridWrapper = new LambdaParamWrapper<>(userid);
        UserModelSetEntity userModel = new UserModelSetEntity();
        List<String> phList = new ArrayList<>();
        phList = activityTrainingCustomizeServiceMapper.getSql1(useridWrapper.param); 
        if ((Buildins.function().length(phList).compareTo(0L) > 0)) {
            userModel = userModelSetEntityService.create(Buildins.function().newWithInitiation(new UserModelSetEntity(), _bean1 -> {
    _bean1.userId = useridWrapper.param; 
    _bean1.modelName = "活动模型训练"; 
    _bean1.type = "1"; 
    _bean1.isUse = IsUseEnumEnum.FIELD_0; 
} )); 
            startTrainingCustomizeService.startTraining(Buildins.function().get(phList, 0L), "活动模型训练", userModel.id);
        } else {
        } 

        return ;
    } 

}
