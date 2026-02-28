package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.RegistrationStatusEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.VerifyTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6583170340A046BBFD1A6CB324D847F6; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.repository.UpdateUerEnrollmentVerifyCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserEnrollmentEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.pernode.verify.api.Controller.VerifyController; 
import com.pernode.verify.api.domain.VerificationResult; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UpdateUerEnrollmentVerifyCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private UpdateUerEnrollmentVerifyCustomizeServiceMapper updateUerEnrollmentVerifyCustomizeServiceMapper;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private VerifyController verifyController;

    @Autowired
    private GetSysDictByCodeCustomizeService getSysDictByCodeCustomizeService;

    @Autowired
    private UserEnrollmentEntityService userEnrollmentEntityService;

    public void updateUerEnrollmentVerify(Long activityId) {
        List<UserEnrollmentEntity> userEnrollmentTotalList = new ArrayList<>();
        String idNumber = "";
        String name = "";
        VerificationResult verifyResult = new VerificationResult();
        List<UserEnrollmentEntity> updateList = new ArrayList<>();
        AnonymousStructure_6583170340A046BBFD1A6CB324D847F6 reviewSysDictList = new AnonymousStructure_6583170340A046BBFD1A6CB324D847F6();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用updateUerEnrollmentVerify入参：")).append(Buildins.function().toString(activityId)).toString()));
        userEnrollmentTotalList = Buildins.function().listTransform(updateUerEnrollmentVerifyCustomizeServiceMapper.getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(activityId), (item) -> item.userEnrollment); 
        if ((Buildins.function().length(userEnrollmentTotalList).compareTo(0L) > 0)) {
            for (Long index = 0L; index < userEnrollmentTotalList.size(); index++) {
                UserEnrollmentEntity item = userEnrollmentTotalList.get(index.intValue());
                idNumber = aesDecService.aesDec(item.userIdNumber); 
                if ((Buildins.function().hasValue(idNumber) && (Buildins.function().length(idNumber).compareTo(18L) > 0))) {
                    idNumber = Buildins.function().subString(idNumber, 0L, 18L); 
                } else {
                } 

                name = aesDecService.aesDec(item.userName); 
                verifyResult = verifyController.verifyDisabledPerson(name, idNumber); 
                reviewSysDictList = getSysDictByCodeCustomizeService.getSysDictByCode("ReviewSwitch", "reviewSwitch"); 
                if ((Buildins.function().equals(reviewSysDictList.sysDictItem.dict_code, "1"))) {
                    if ((Buildins.function().equals(verifyResult.special, true))) {
                        item.verify = VerifyTypeEnum.FIELD_1; 
                        item.updatedTime = Buildins.function().currDateTime("global"); 

                    } else {
                        item.updatedTime = Buildins.function().currDateTime("global"); 
                        item.verify = VerifyTypeEnum.FIELD_2; 

                    } 

                } else {
                    if ((Buildins.function().equals(verifyResult.special, true))) {
                        item.updatedTime = Buildins.function().currDateTime("global"); 
                        item.registrationStatus = RegistrationStatusEnum.FIELD_1; 
                        item.verify = VerifyTypeEnum.FIELD_1; 
                        item.reason = "核验通过，欢迎参与活动！"; 

                    } else {
                        item.updatedTime = Buildins.function().currDateTime("global"); 
                        item.registrationStatus = RegistrationStatusEnum.FIELD_2; 
                        item.verify = VerifyTypeEnum.FIELD_2; 
                        item.reason = "抱歉，您的报名资格未通过审核"; 

                    } 

                } 

                Buildins.function().add(updateList, item);
            } 

            if ((Buildins.function().length(userEnrollmentTotalList).compareTo(0L) > 0)) {
                userEnrollmentEntityService.batchUpdate(updateList, Arrays.asList("id", "updatedTime", "verify", "registrationStatus", "reason"));
            } else {
            } 

        } else {
        } 

        return ;
    } 

}
