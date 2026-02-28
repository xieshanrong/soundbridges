package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CACD5355A1D182591C8B4B78879C230; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadUserEnrollmentPageTableViewCo2CustomizeServiceMapper {

List<AnonymousStructure_6CACD5355A1D182591C8B4B78879C230> getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(@Param("filter") UserEnrollmentEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("startTime") ZonedDateTime startTime, @Param("endTime") ZonedDateTime endTime, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(@Param("filter") UserEnrollmentEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("startTime") ZonedDateTime startTime, @Param("endTime") ZonedDateTime endTime, @Param("sort") String sort, @Param("order") String order); 

}
