package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentWhitelistEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.RegistrationStatusEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.VerifyTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CACD5355A1D182591C8B4B78879C230; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.javalogic.DesensitizeNameService; 
import com.defaulttenant.soundbridges.repository.ImportWhilteHandleCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserEnrollmentEntityService; 
import com.defaulttenant.soundbridges.service.entities.UserEnrollmentWhitelistEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ImportWhilteHandleCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private DesensitizeNameService desensitizeNameService;

    @Autowired
    private ImportWhilteHandleCustomizeServiceMapper importWhilteHandleCustomizeServiceMapper;

    @Autowired
    private UserEnrollmentWhitelistEntityService userEnrollmentWhitelistEntityService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private UserEnrollmentEntityService userEnrollmentEntityService;

    public String importWhilteHandle(List<String> param1) {
        UserEnrollmentWhitelistEntity po = new UserEnrollmentWhitelistEntity();
        String ph = "";
        String name = "";
        List<UserEnrollmentWhitelistEntity> list = new ArrayList<>();
        UserEnrollmentEntity newPo = new UserEnrollmentEntity();
        LambdaParamWrapper<Long> activityId = new LambdaParamWrapper<>(0L);
        List<UserEnrollmentEntity> newList = new ArrayList<>();
        List<UserEnrollmentWhitelistEntity> allList = new ArrayList<>();
        List<String> phList = new ArrayList<>();
        List<AnonymousStructure_6CACD5355A1D182591C8B4B78879C230> selList = new ArrayList<>();
        List<String> selPhList = new ArrayList<>();
        List<UserEnrollmentWhitelistEntity> newUpdate = new ArrayList<>();
        UserEnrollmentWhitelistEntity head = new UserEnrollmentWhitelistEntity();
        List<UserEnrollmentWhitelistEntity> newAddList = new ArrayList<>();
        String result = "";
        for (Long index = 0L; index < param1.size(); index++) {
            String item = param1.get(index.intValue());
            po = JacksonUtils.fromJson(item, UserEnrollmentWhitelistEntity.class); 
            Buildins.function().add(allList, Buildins.function().clone(po));
        } 

        allList = Buildins.function().listDistinctBy(allList, Buildins.function().newWithInitiation(new ArrayList<>(), _list1 -> {
    _list1.add((item) -> item.phone);
} )); 
        for (Long index = 0L; index < allList.size(); index++) {
            UserEnrollmentWhitelistEntity item = allList.get(index.intValue());
            ph = item.phone; 
            name = item.denseUserName; 
            item.phone = aesEncService.aesEnc(ph); 
            item.denseUserName = desensitizeNameService.desensitizeName(name); 
            item.userName = aesEncService.aesEnc(name); 
            item.densePhone = Buildins.function().replace(ph, Buildins.function().subString(ph, 3L, 4L), "****"); 

            Buildins.function().add(list, Buildins.function().clone(item));
        } 

        for (Long index = 0L; index < list.size(); index++) {
            UserEnrollmentWhitelistEntity item = list.get(index.intValue());
            newUpdate = Buildins.function().listTransform(importWhilteHandleCustomizeServiceMapper.getAnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956(item), (item1) -> item1.userEnrollmentWhitelist); 
            if ((Buildins.function().length(newUpdate).compareTo(0L) > 0)) {
                head = Buildins.function().get(newUpdate, 0L); 
                item.id = head.id; 
                item.createdTime = head.createdTime; 
                item.createdBy = head.createdBy; 

                userEnrollmentWhitelistEntityService.createOrUpdate(item, null);
            } else {
                userEnrollmentWhitelistEntityService.createOrUpdate(item, null);
            } 

        } 

        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            phList = Buildins.function().listTransform(list, (item) -> item.phone); 
            selList = importWhilteHandleCustomizeServiceMapper.getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(phList); 
            selPhList = Buildins.function().listTransform(selList, (item) -> item.userEnrollment.userPhone); 
        } else {
        } 

        list = Buildins.function().listDistinctBy(list, Buildins.function().newWithInitiation(new ArrayList<>(), _list1 -> {
    _list1.add((item) -> item.phone);
} )); 
        for (Long index = 0L; index < list.size(); index++) {
            UserEnrollmentWhitelistEntity item = list.get(index.intValue());
            if (Buildins.function().contains(selPhList, item.phone)) {
            } else {
                Buildins.function().add(newAddList, Buildins.function().clone(item));
            } 

        } 

        activityId.param = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("followActivityId"), Long.class); 
        for (Long index = 0L; index < newAddList.size(); index++) {
            LambdaParamWrapper<UserEnrollmentWhitelistEntity> item = new LambdaParamWrapper<>(newAddList.get(index.intValue()));
            newPo = Buildins.function().newWithInitiation(new UserEnrollmentEntity(), _bean1 -> {
    _bean1.userPhone = item.param.phone; 
    _bean1.userName = item.param.userName; 
    _bean1.densePhone = item.param.densePhone; 
    _bean1.denseUserName = item.param.denseUserName; 
    _bean1.isWhitelist = IsUseEnumEnum.FIELD_1; 
    _bean1.isDelete = IsUseEnumEnum.FIELD_0; 
    _bean1.verify = VerifyTypeEnum.FIELD_1; 
    _bean1.isRead = true; 
    _bean1.registrationStatus = RegistrationStatusEnum.FIELD_1; 
    _bean1.submissionTime = Buildins.function().currDateTime("global"); 
    _bean1.activityId = activityId.param; 
} ); 
            Buildins.function().add(newList, Buildins.function().clone(newPo));
        } 

        if ((Buildins.function().length(newList).compareTo(0L) > 0)) {
            userEnrollmentEntityService.batchCreate(newList);
        } else {
        } 

        return result;
    } 

}
