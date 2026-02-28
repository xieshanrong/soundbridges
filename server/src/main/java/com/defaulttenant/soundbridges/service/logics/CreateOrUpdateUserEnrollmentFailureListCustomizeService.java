package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentFailureListEntity; 
import com.defaulttenant.soundbridges.javalogic.AesDecFrontService; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.javalogic.DesensitizeNameService; 
import com.defaulttenant.soundbridges.repository.CreateOrUpdateUserEnrollmentFailureListCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserEnrollmentFailureListEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateOrUpdateUserEnrollmentFailureListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesDecFrontService aesDecFrontService;

    @Autowired
    private CreateOrUpdateUserEnrollmentFailureListCustomizeServiceMapper createOrUpdateUserEnrollmentFailureListCustomizeServiceMapper;

    @Autowired
    private DesensitizeNameService desensitizeNameService;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private UserEnrollmentFailureListEntityService userEnrollmentFailureListEntityService;

    public void createOrUpdateUserEnrollmentFailureList(UserEnrollmentFailureListEntity userEnrollmentFaulure) {
        List<UserEnrollmentFailureListEntity> failureList = new ArrayList<>();
        String phoneStr = "";
        String userIdNumberFront = "";
        String userNameFront = "";
        String denseUserName = "";
        String densePhone = "";
        String denseUserIdNumber = "";
        String aesPhone = "";
        UserEnrollmentFailureListEntity userEnrollmentFailure = new UserEnrollmentFailureListEntity();
        String aesUserName = "";
        String aesUserIdNumber = "";
        aesPhone = Buildins.function().mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "Phone"); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用createOrUpdateUserEnrollmentFailureList入参：")).append(Buildins.function().toString(userEnrollmentFaulure)).append(Buildins.function().toString("，入参手机号码：")).append(Buildins.function().toString(aesDecFrontService.aesDecFront(userEnrollmentFaulure.userPhone))).append(Buildins.function().toString("，当前手机号码：")).append(Buildins.function().toString(aesPhone)).toString()));
        failureList = Buildins.function().listTransform(createOrUpdateUserEnrollmentFailureListCustomizeServiceMapper.getAnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3(aesPhone, userEnrollmentFaulure), (item) -> item.userEnrollmentFailureList); 
        userIdNumberFront = aesDecFrontService.aesDecFront(userEnrollmentFaulure.userIdNumber); 
        userNameFront = aesDecFrontService.aesDecFront(userEnrollmentFaulure.userName); 
        denseUserName = desensitizeNameService.desensitizeName(userNameFront); 
        aesUserName = aesEncService.aesEnc(userNameFront); 
        aesUserIdNumber = aesEncService.aesEnc(userIdNumberFront); 
        denseUserIdNumber = Buildins.function().replace(userIdNumberFront, Buildins.function().subString(userIdNumberFront, 6L, 8L), "********"); 
        phoneStr = aesDecService.aesDec(aesPhone); 
        densePhone = Buildins.function().replace(Buildins.function().clone(phoneStr), Buildins.function().subString(Buildins.function().clone(phoneStr), 3L, 4L), "****"); 
        if ((Buildins.function().length(failureList).compareTo(0L) > 0)) {
            userEnrollmentFailure = Buildins.function().listHead(failureList); 
            userEnrollmentFailure.updatedTime = Buildins.function().currDateTime("global"); 
            userEnrollmentFailure.userName = aesUserName; 
            userEnrollmentFailure.userPhone = aesPhone; 
            userEnrollmentFailure.userIdNumber = aesUserIdNumber; 
            userEnrollmentFailure.denseUserIdNumber = denseUserIdNumber; 
            userEnrollmentFailure.denseUserName = denseUserName; 
            userEnrollmentFailure.densePhone = densePhone; 

            userEnrollmentFailureListEntityService.update(userEnrollmentFailure, Arrays.asList("id", "updatedTime", "userName", "userPhone", "userIdNumber", "denseUserIdNumber", "denseUserName", "densePhone"));
        } else {
            userEnrollmentFaulure.userName = aesUserName; 
            userEnrollmentFaulure.userPhone = aesPhone; 
            userEnrollmentFaulure.userIdNumber = aesUserIdNumber; 
            userEnrollmentFaulure.denseUserIdNumber = denseUserIdNumber; 
            userEnrollmentFaulure.denseUserName = denseUserName; 
            userEnrollmentFaulure.densePhone = densePhone; 

            userEnrollmentFailureListEntityService.create(userEnrollmentFaulure);
        } 

        return ;
    } 

}
