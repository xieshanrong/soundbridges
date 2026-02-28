package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundActivityEntity; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.RegistrationStatusEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.VerifyTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.RegistrationLoginParamStructure; 
import com.defaulttenant.soundbridges.javalogic.AesDecFrontService; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncFrontRervice; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.javalogic.DesensitizeNameService; 
import com.defaulttenant.soundbridges.service.entities.SoundActivityEntityService; 
import com.defaulttenant.soundbridges.service.entities.UserEnrollmentEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.pernode.verify.api.domain.VerificationResult; 
import java.util.Arrays; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateOrUpdateRegistrationLoginCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SoundActivityEntityService soundActivityEntityService;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private AesDecFrontService aesDecFrontService;

    @Autowired
    private DesensitizeNameService desensitizeNameService;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private UserEnrollmentEntityService userEnrollmentEntityService;

    @Autowired
    private AesEncFrontRervice aesEncFrontRervice;

    public RegistrationLoginParamStructure createOrUpdateRegistrationLogin(UserEnrollmentEntity addParam) {
        UserEnrollmentEntity updateResult = new UserEnrollmentEntity();
        UserEnrollmentEntity addResult = new UserEnrollmentEntity();
        String userId = "";
        SoundActivityEntity soundActivity = new SoundActivityEntity();
        String phone = "";
        String denseUserIdNumber = "";
        String userIdNumber = "";
        String phoneStr = "";
        String userName = "";
        String name = "";
        VerificationResult resultVerify = new VerificationResult();
        String userNameFront = "";
        String densePhone = "";
        String aesUserNmae = "";
        String aesUserIdNumber = "";
        RegistrationLoginParamStructure result = new RegistrationLoginParamStructure();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        phone = Buildins.function().mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "Phone"); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用createRegistrationLogin入参：")).append(Buildins.function().toString(addParam)).append(Buildins.function().toString("，userId：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",ph：")).append(Buildins.function().toString(phone)).toString()));
        if (Buildins.function().hasValue(addParam.userName, addParam.userPhone, addParam.userIdNumber)) {
            soundActivity = soundActivityEntityService.get(addParam.activityId); 
            phoneStr = aesDecService.aesDec(phone); 
            userIdNumber = aesDecFrontService.aesDecFront(addParam.userIdNumber); 
            userNameFront = aesDecFrontService.aesDecFront(addParam.userName); 
            userName = desensitizeNameService.desensitizeName(userNameFront); 
            denseUserIdNumber = Buildins.function().replace(userIdNumber, Buildins.function().subString(userIdNumber, 6L, 8L), "********"); 
            densePhone = Buildins.function().replace(Buildins.function().clone(phoneStr), Buildins.function().subString(Buildins.function().clone(phoneStr), 3L, 4L), "****"); 
            aesUserNmae = aesEncService.aesEnc(aesDecFrontService.aesDecFront(addParam.userName)); 
            aesUserIdNumber = aesEncService.aesEnc(userIdNumber); 
            addParam.registrationStatus = RegistrationStatusEnum.FIELD_1; 
            addParam.verify = VerifyTypeEnum.FIELD_1; 

            if (Buildins.function().hasValue(addParam.id)) {
                addParam.updatedTime = Buildins.function().currDateTime("global"); 
                addParam.submissionTime = addParam.updatedTime; 
                addParam.expTime = soundActivity.registrationEndTime; 
                addParam.denseUserIdNumber = denseUserIdNumber; 
                addParam.denseUserName = userName; 
                addParam.densePhone = densePhone; 
                addParam.userName = aesUserNmae; 
                addParam.userIdNumber = aesUserIdNumber; 

                updateResult = userEnrollmentEntityService.update(addParam, Arrays.asList("id", "updatedTime", "updatedBy", "userName", "userIdNumber", "submissionTime", "expTime", "verify", "registrationStatus", "densePhone", "denseUserIdNumber", "denseUserName")); 
                updateResult.userName = aesEncFrontRervice.aesEncFront(aesDecService.aesDec(updateResult.userName)); 
                updateResult.userPhone = aesEncFrontRervice.aesEncFront(aesDecService.aesDec(updateResult.userPhone)); 
                updateResult.userIdNumber = aesEncFrontRervice.aesEncFront(aesDecService.aesDec(updateResult.userIdNumber)); 

                result.code = "0"; 
                result.msg = "更新成功"; 
                result.data = updateResult; 

            } else {
                addParam.userId = userId; 
                addParam.userPhone = phone; 
                addParam.submissionTime = Buildins.function().currDateTime("global"); 
                addParam.expTime = soundActivity.registrationEndTime; 
                addParam.denseUserIdNumber = denseUserIdNumber; 
                addParam.denseUserName = userName; 
                addParam.densePhone = densePhone; 
                addParam.userName = aesUserNmae; 
                addParam.userIdNumber = aesUserIdNumber; 

                addResult = userEnrollmentEntityService.create(addParam); 
                addResult.userName = aesEncFrontRervice.aesEncFront(aesDecService.aesDec(addResult.userName)); 
                addResult.userIdNumber = aesEncFrontRervice.aesEncFront(aesDecService.aesDec(addResult.userIdNumber)); 
                addResult.userPhone = aesEncFrontRervice.aesEncFront(aesDecService.aesDec(addResult.userPhone)); 

                result.code = "0"; 
                result.msg = "创建成功"; 
                result.data = addResult; 

            } 

        } else {
            result.code = "1"; 
            result.msg = "必填参数不能为空"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用createOrUpdateRegistrationLogin回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
