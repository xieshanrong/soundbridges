package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.enumeration.SessionTypeEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_76A071743072FD46E866EFAFF39BA716; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface FetchCurUserSessionContentPageCustomizeServiceMapper {

List<AnonymousStructure_76A071743072FD46E866EFAFF39BA716> getAnonymousStructure_76A071743072FD46E866EFAFF39BA716(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sessionType") SessionTypeEnumEnum sessionType, @Param("createdTime") ZonedDateTime createdTime, @Param("sessionId") Long sessionId, @Param("type") String type, @Param("userId") String userId); 

Long countAnonymousStructure_76A071743072FD46E866EFAFF39BA716(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sessionType") SessionTypeEnumEnum sessionType, @Param("createdTime") ZonedDateTime createdTime, @Param("sessionId") Long sessionId, @Param("type") String type, @Param("userId") String userId); 

}
