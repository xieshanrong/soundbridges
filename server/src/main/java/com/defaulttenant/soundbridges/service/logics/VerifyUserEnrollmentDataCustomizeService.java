package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.VerifyTypeEnum; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.VerifyUserEnrollmentDataCustomizeServiceMapper; 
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
public class VerifyUserEnrollmentDataCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private VerifyUserEnrollmentDataCustomizeServiceMapper verifyUserEnrollmentDataCustomizeServiceMapper;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private UserEnrollmentEntityService userEnrollmentEntityService;

    public String verifyUserEnrollmentData(List<String> importParam) {
        UserEnrollmentEntity verufyUserEnrollment = new UserEnrollmentEntity();
        List<UserEnrollmentEntity> userEnrollmentTotalList = new ArrayList<>();
        Long activityId = 0L;
        ZonedDateTime currentTime = ZonedDateTime.now();
        String result = "";
        for (Long index = 0L; index < importParam.size(); index++) {
            String item = importParam.get(index.intValue());
            activityId = JacksonUtils.fromJson(item, UserEnrollmentEntity.class).activityId; 
            break; 
        } 

        currentTime = Buildins.function().currDateTime("global"); 
        userEnrollmentTotalList = Buildins.function().listTransform(verifyUserEnrollmentDataCustomizeServiceMapper.getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(activityId), (item) -> item.userEnrollment); 
        if ((Buildins.function().length(userEnrollmentTotalList).compareTo(0L) > 0)) {
            for (Long index = 0L; index < userEnrollmentTotalList.size(); index++) {
                UserEnrollmentEntity item = userEnrollmentTotalList.get(index.intValue());
                for (Long index1 = 0L; index1 < importParam.size(); index1++) {
                    String item1 = importParam.get(index1.intValue());
                    verufyUserEnrollment = JacksonUtils.fromJson(item1, UserEnrollmentEntity.class); 
                    verufyUserEnrollment.userIdNumber = aesEncService.aesEnc(verufyUserEnrollment.userIdNumber); 
                    verufyUserEnrollment.userName = aesEncService.aesEnc(verufyUserEnrollment.userName); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("verufyUserEnrollment是什么：")).append(Buildins.function().toString(verufyUserEnrollment)).toString()));
                    if (((Buildins.function().equals(item.userName, verufyUserEnrollment.userName)) && (Buildins.function().equals(item.userIdNumber, verufyUserEnrollment.userIdNumber)))) {
                        item.verify = VerifyTypeEnum.FIELD_1; 
                        item.updatedTime = Buildins.function().currDateTime("global"); 

                        userEnrollmentEntityService.update(item, Arrays.asList("id", "verify", "updatedTime"));
                        break; 
                    } else {
                        item.updatedTime = Buildins.function().currDateTime("global"); 
                        item.verify = VerifyTypeEnum.FIELD_2; 

                        userEnrollmentEntityService.update(item, Arrays.asList("id", "verify", "updatedTime"));
                    } 

                } 

            } 

        } else {
        } 

        return result;
    } 

}
