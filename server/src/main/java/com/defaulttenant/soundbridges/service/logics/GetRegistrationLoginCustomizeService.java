package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncFrontRervice; 
import com.defaulttenant.soundbridges.repository.GetRegistrationLoginCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserEnrollmentEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetRegistrationLoginCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private UserEnrollmentEntityService userEnrollmentEntityService;

    @Autowired
    private AesEncFrontRervice aesEncFrontRervice;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private GetRegistrationLoginCustomizeServiceMapper getRegistrationLoginCustomizeServiceMapper;

    public UserEnrollmentEntity getRegistrationLogin(Long activeId, Long id) {
        List<UserEnrollmentEntity> registrationLoginData = new ArrayList<>();
        String userId = "";
        UserEnrollmentEntity resultUser = new UserEnrollmentEntity();
        String phone = "";
        UserEnrollmentEntity result = new UserEnrollmentEntity();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        phone = Buildins.function().mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "Phone"); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getRegistrationLogin入参activeId：")).append(Buildins.function().toString(activeId)).append(Buildins.function().toString("，userId：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，id：")).append(Buildins.function().toString(id)).append(Buildins.function().toString(",phone:")).append(Buildins.function().toString(phone)).toString()));
        if (Buildins.function().hasValue(id)) {
            resultUser = userEnrollmentEntityService.get(id); 
            resultUser.userIdNumber = aesEncFrontRervice.aesEncFront(aesDecService.aesDec(resultUser.userIdNumber)); 
            resultUser.userPhone = aesEncFrontRervice.aesEncFront(aesDecService.aesDec(resultUser.userPhone)); 
            resultUser.userName = aesEncFrontRervice.aesEncFront(aesDecService.aesDec(resultUser.userName)); 

            result = resultUser; 
        } else {
            registrationLoginData = Buildins.function().listTransform(getRegistrationLoginCustomizeServiceMapper.getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(phone, activeId), (item) -> item.userEnrollment); 
            if ((Buildins.function().length(registrationLoginData).compareTo(0L) > 0)) {
                resultUser = Buildins.function().listHead(registrationLoginData); 
                resultUser.userIdNumber = aesEncFrontRervice.aesEncFront(aesDecService.aesDec(resultUser.userIdNumber)); 
                resultUser.userPhone = aesEncFrontRervice.aesEncFront(aesDecService.aesDec(resultUser.userPhone)); 
                resultUser.userName = aesEncFrontRervice.aesEncFront(aesDecService.aesDec(resultUser.userName)); 

                result = resultUser; 
            } else {
                result = Buildins.function().newWithInitiation(new UserEnrollmentEntity(), _bean1 -> {}); 
            } 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getRegistrationLogin回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
