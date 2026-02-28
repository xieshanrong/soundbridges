package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SmsSendRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadSendSmsRecordTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6> getAnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6(@Param("filter") SmsSendRecordEntity filter, @Param("phone") String phone, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("startTime") ZonedDateTime startTime, @Param("endTime") ZonedDateTime endTime, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6(@Param("filter") SmsSendRecordEntity filter, @Param("phone") String phone, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("startTime") ZonedDateTime startTime, @Param("endTime") ZonedDateTime endTime, @Param("sort") String sort, @Param("order") String order); 

}
