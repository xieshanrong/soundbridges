package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.RegistrationStatusEnum; 
import com.defaulttenant.soundbridges.repository.ScheduledTaskUserEnrollmentCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserEnrollmentEntityService; 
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
public class ScheduledTaskUserEnrollmentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ScheduledTaskUserEnrollmentCustomizeServiceMapper scheduledTaskUserEnrollmentCustomizeServiceMapper;

    @Autowired
    private UserEnrollmentEntityService userEnrollmentEntityService;

    public void scheduledTaskUserEnrollment() {
        ZonedDateTime currentUser = ZonedDateTime.now();
        List<UserEnrollmentEntity> res = new ArrayList<>();
        List<UserEnrollmentEntity> updateUserEnrollmentList = new ArrayList<>();
        currentUser = Buildins.function().currDateTime("global"); 
        res = Buildins.function().listTransform(scheduledTaskUserEnrollmentCustomizeServiceMapper.getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(currentUser), (item) -> item.userEnrollment); 
        if ((Buildins.function().length(res).compareTo(0L) > 0)) {
            for (Long index = 0L; index < res.size(); index++) {
                UserEnrollmentEntity item = res.get(index.intValue());
                if ((Buildins.function().equals(item.registrationStatus, RegistrationStatusEnum.FIELD_4))) {
                    item.registrationStatus = RegistrationStatusEnum.FIELD_0; 
                    Buildins.function().add(updateUserEnrollmentList, item);
                } else {
                } 

            } 

            if ((Buildins.function().length(updateUserEnrollmentList).compareTo(0L) > 0)) {
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("更新报名数据：")).append(Buildins.function().toString(updateUserEnrollmentList)).toString()));
                userEnrollmentEntityService.batchUpdate(updateUserEnrollmentList, Arrays.asList("id", "registrationStatus"));
            } else {
            } 

        } else {
        } 

        return ;
    } 

}
