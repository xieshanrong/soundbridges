package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentWhitelistEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.RegistrationStatusEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.VerifyTypeEnum; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.javalogic.DesensitizeNameService; 
import com.defaulttenant.soundbridges.repository.InsertWhiteCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserEnrollmentEntityService; 
import com.defaulttenant.soundbridges.service.entities.UserEnrollmentWhitelistEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class InsertWhiteCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private InsertWhiteCustomizeServiceMapper insertWhiteCustomizeServiceMapper;

    @Autowired
    private DesensitizeNameService desensitizeNameService;

    @Autowired
    private UserEnrollmentWhitelistEntityService userEnrollmentWhitelistEntityService;

    @Autowired
    private UserEnrollmentEntityService userEnrollmentEntityService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    public void insertWhite(UserEnrollmentWhitelistEntity param1) {
        LambdaParamWrapper<UserEnrollmentWhitelistEntity> param1Wrapper = new LambdaParamWrapper<>(param1);
        String name = "";
        String ph = "";
        List<UserEnrollmentWhitelistEntity> whitePo = new ArrayList<>();
        UserEnrollmentWhitelistEntity head = new UserEnrollmentWhitelistEntity();
        List<UserEnrollmentEntity> selList = new ArrayList<>();
        UserEnrollmentEntity newHead = new UserEnrollmentEntity();
        UserEnrollmentEntity newPo = new UserEnrollmentEntity();
        LambdaParamWrapper<Long> activityId = new LambdaParamWrapper<>(0L);
        String enPh = "";
        name = param1Wrapper.param.userName; 
        ph = param1Wrapper.param.phone; 
        enPh = aesEncService.aesEnc(ph); 
        whitePo = Buildins.function().listTransform(insertWhiteCustomizeServiceMapper.getAnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956(enPh), (item) -> item.userEnrollmentWhitelist); 
        param1Wrapper.param.phone = aesEncService.aesEnc(ph); 
        param1Wrapper.param.denseUserName = desensitizeNameService.desensitizeName(name); 
        param1Wrapper.param.userName = aesEncService.aesEnc(name); 
        param1Wrapper.param.densePhone = Buildins.function().replace(ph, Buildins.function().subString(ph, 3L, 4L), "****"); 

        if ((Buildins.function().length(whitePo).compareTo(0L) > 0)) {
            head = Buildins.function().get(whitePo, 0L); 
            head.densePhone = param1Wrapper.param.densePhone; 
            head.denseUserName = param1Wrapper.param.denseUserName; 
            head.userName = param1Wrapper.param.userName; 

            userEnrollmentWhitelistEntityService.createOrUpdate(head, null);
        } else {
            userEnrollmentWhitelistEntityService.create(param1Wrapper.param);
        } 

        selList = Buildins.function().listTransform(insertWhiteCustomizeServiceMapper.getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(enPh), (item) -> item.userEnrollment); 
        if ((Buildins.function().length(selList).compareTo(0L) > 0)) {
            newHead = Buildins.function().listHead(selList); 
            newPo.userPhone = param1Wrapper.param.phone; 
            newPo.densePhone = param1Wrapper.param.densePhone; 
            newPo.denseUserName = param1Wrapper.param.denseUserName; 
            newPo.userName = param1Wrapper.param.userName; 

            userEnrollmentEntityService.update(newPo, Arrays.asList("id", "userName", "userPhone", "densePhone", "denseUserName"));
        } else {
            activityId.param = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("followActivityId"), Long.class); 
            newPo = Buildins.function().newWithInitiation(new UserEnrollmentEntity(), _bean1 -> {
    _bean1.isWhitelist = IsUseEnumEnum.FIELD_1; 
    _bean1.isDelete = IsUseEnumEnum.FIELD_0; 
    _bean1.verify = VerifyTypeEnum.FIELD_1; 
    _bean1.isRead = true; 
    _bean1.registrationStatus = RegistrationStatusEnum.FIELD_1; 
    _bean1.submissionTime = Buildins.function().currDateTime("global"); 
    _bean1.activityId = activityId.param; 
    _bean1.userPhone = param1Wrapper.param.phone; 
    _bean1.userName = param1Wrapper.param.userName; 
    _bean1.densePhone = param1Wrapper.param.densePhone; 
    _bean1.denseUserName = param1Wrapper.param.denseUserName; 
} ); 
            userEnrollmentEntityService.create(newPo);
        } 

        return ;
    } 

}
