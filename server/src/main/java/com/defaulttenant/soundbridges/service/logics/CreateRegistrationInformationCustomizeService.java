package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentFailureListEntity; 
import com.defaulttenant.soundbridges.domain.structure.IDaasParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.RegistrationInfoResultStructure; 
import com.defaulttenant.soundbridges.domain.structure.RegistrationLoginParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.IDaaS.ApiReturnOfGetThreeCertificatePersonStructure; 
import com.defaulttenant.soundbridges.javalogic.AesDecFrontService; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.CreateRegistrationInformationCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.pernode.verify.api.domain.VerificationResult; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateRegistrationInformationCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private AesDecFrontService aesDecFrontService;

    @Autowired
    private CreateRegistrationInformationCustomizeServiceMapper createRegistrationInformationCustomizeServiceMapper;

    @Autowired
    private VerifyCodeCustomizeService verifyCodeCustomizeService;

    @Autowired
    private ThreefactorauthIDaaSCustomizeService threefactorauthIDaaSCustomizeService;

    @Autowired
    private GetVerifyNewCustomizeService getVerifyNewCustomizeService;

    @Autowired
    private CreateOrUpdateRegistrationLoginCustomizeService createOrUpdateRegistrationLoginCustomizeService;

    @Autowired
    private CreateOrUpdateUserEnrollmentFailureListCustomizeService createOrUpdateUserEnrollmentFailureListCustomizeService;

    public RegistrationInfoResultStructure createRegistrationInformation(Long activityId, String userName, String userPhone, String userIdNumber, String code) {
        IDaasParamStructure userData = new IDaasParamStructure();
        ApiReturnOfGetThreeCertificatePersonStructure idaasReuslt = new ApiReturnOfGetThreeCertificatePersonStructure();
        VerificationResult verifyResult = new VerificationResult();
        UserEnrollmentEntity addParam = new UserEnrollmentEntity();
        RegistrationLoginParamStructure userEnrollmentResult = new RegistrationLoginParamStructure();
        StandardReturnStructure verifyCodeResult = new StandardReturnStructure();
        String denseUserIdNumber = "";
        String denseUserPhone = "";
        List<UserEnrollmentEntity> isExistUserEnrollmentList = new ArrayList<>();
        String userId = "";
        UserEnrollmentFailureListEntity ueFailure = new UserEnrollmentFailureListEntity();
        RegistrationInfoResultStructure result = new RegistrationInfoResultStructure();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用createRegistrationInformation入参activityId：")).append(Buildins.function().toString(activityId)).append(Buildins.function().toString("，userName：")).append(Buildins.function().toString(userName)).append(Buildins.function().toString("，userPhone：")).append(Buildins.function().toString(userPhone)).append(Buildins.function().toString("，userIdNumber：")).append(Buildins.function().toString(userIdNumber)).append(Buildins.function().toString("，userId:")).append(Buildins.function().toString(userId)).toString()));
        userData.userName = userName; 
        userData.userPhone = userPhone; 
        userData.userIdNumber = userIdNumber; 

        denseUserIdNumber = aesEncService.aesEnc(aesDecFrontService.aesDecFront(userIdNumber)); 
        denseUserPhone = aesEncService.aesEnc(aesDecFrontService.aesDecFront(userPhone)); 
        isExistUserEnrollmentList = Buildins.function().listTransform(createRegistrationInformationCustomizeServiceMapper.getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(denseUserPhone, userId, denseUserIdNumber), (item) -> item.userEnrollment); 
        if ((Buildins.function().length(isExistUserEnrollmentList).compareTo(0L) > 0)) {
            result.code = "1"; 
            result.msg = "该手机号或证件号已存在认证成功记录，不允许重复认证!"; 

        } else {
            verifyCodeResult = verifyCodeCustomizeService.verifyCode(code); 
            if ((Buildins.function().equals(verifyCodeResult.code, "0"))) {
                idaasReuslt = threefactorauthIDaaSCustomizeService.threefactorauthIDaaS(userData); 
                if ((Buildins.function().equals(idaasReuslt.code, "000000"))) {
                    verifyResult = getVerifyNewCustomizeService.getVerifyNew(userName, userIdNumber); 
                    addParam.activityId = activityId; 
                    addParam.userName = userName; 
                    addParam.userIdNumber = userIdNumber; 
                    addParam.userPhone = userPhone; 

                    if ((Buildins.function().equals(verifyResult.special, true))) {
                        userEnrollmentResult = createOrUpdateRegistrationLoginCustomizeService.createOrUpdateRegistrationLogin(addParam); 
                        if ((Buildins.function().equals(userEnrollmentResult.code, "0"))) {
                            result.code = "0"; 
                            result.msg = "登记成功"; 

                        } else {
                            result.code = "3"; 
                            result.msg = userEnrollmentResult.msg; 

                        } 

                    } else {
                        ueFailure.activityId = activityId; 
                        ueFailure.userName = userName; 
                        ueFailure.userPhone = userPhone; 
                        ueFailure.userIdNumber = userIdNumber; 

                        createOrUpdateUserEnrollmentFailureListCustomizeService.createOrUpdateUserEnrollmentFailureList(ueFailure);
                        result.code = "2"; 
                        result.msg = "残疾人身份信息校验失败"; 

                    } 

                } else {
                    result.code = "1"; 
                    result.msg = "姓名或残疾人证号输入有误，请核对后重新填写!"; 

                } 

            } else {
                result.code = "3"; 
                result.msg = verifyCodeResult.msg; 

            } 

        } 

        return result;
    } 

}
