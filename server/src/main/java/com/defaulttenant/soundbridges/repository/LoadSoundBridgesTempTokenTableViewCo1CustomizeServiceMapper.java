package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadSoundBridgesTempTokenTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5> getAnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5(@Param("filter") SoundBridgesTempTokenEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("startTime") ZonedDateTime startTime, @Param("endTime") ZonedDateTime endTime, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5(@Param("filter") SoundBridgesTempTokenEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("startTime") ZonedDateTime startTime, @Param("endTime") ZonedDateTime endTime, @Param("sort") String sort, @Param("order") String order); 

}
