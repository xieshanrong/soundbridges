package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.RegistrationStatusEnum; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.HandleUserEnrollmentDataCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserEnrollmentEntityService; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class HandleUserEnrollmentDataCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private HandleUserEnrollmentDataCustomizeServiceMapper handleUserEnrollmentDataCustomizeServiceMapper;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private UserEnrollmentEntityService userEnrollmentEntityService;

    public String handleUserEnrollmentData(List<String> importParam) {
        UserEnrollmentEntity userEnrollment = new UserEnrollmentEntity();
        ZonedDateTime currentTime = ZonedDateTime.now();
        Long activityId = 0L;
        List<UserEnrollmentEntity> userEnrollmentTotalList = new ArrayList<>();
        String result = "";
        for (Long index = 0L; index < importParam.size(); index++) {
            String item = importParam.get(index.intValue());
            activityId = JacksonUtils.fromJson(item, UserEnrollmentEntity.class).activityId; 
            break; 
        } 

        currentTime = Buildins.function().currDateTime("global"); 
        userEnrollmentTotalList = Buildins.function().listTransform(handleUserEnrollmentDataCustomizeServiceMapper.getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(activityId), (item) -> item.userEnrollment); 
        if ((Buildins.function().length(userEnrollmentTotalList).compareTo(0L) > 0)) {
            for (Long index = 0L; index < userEnrollmentTotalList.size(); index++) {
                UserEnrollmentEntity item = userEnrollmentTotalList.get(index.intValue());
                for (Long index1 = 0L; index1 < importParam.size(); index1++) {
                    String item1 = importParam.get(index1.intValue());
                    userEnrollment = JacksonUtils.fromJson(item1, UserEnrollmentEntity.class); 
                    userEnrollment.userIdNumber = aesEncService.aesEnc(userEnrollment.userIdNumber); 
                    userEnrollment.userName = aesEncService.aesEnc(userEnrollment.userName); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("userEnrollment是什么：")).append(Buildins.function().toString(userEnrollment)).toString()));
                    if (((Buildins.function().equals(item.userName, userEnrollment.userName)) && (Buildins.function().equals(item.userIdNumber, userEnrollment.userIdNumber)))) {
                        item.registrationStatus = RegistrationStatusEnum.FIELD_1; 
                        item.reason = "核验通过，欢迎参与活动！"; 

                        userEnrollmentEntityService.update(item, Arrays.asList("id", "reason", "registrationStatus"));
                        break; 
                    } else {
                        item.registrationStatus = RegistrationStatusEnum.FIELD_2; 
                        item.reason = "抱歉，您的报名资格未通过审核"; 

                        userEnrollmentEntityService.update(item, Arrays.asList("id", "reason", "registrationStatus"));
                    } 

                } 

            } 

        } else {
        } 

        return result;
    } 

}
