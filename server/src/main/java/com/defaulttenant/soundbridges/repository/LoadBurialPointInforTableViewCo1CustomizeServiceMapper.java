package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.BurialPointInforEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_671418A7006112B0C46D670B76F7DF4B; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadBurialPointInforTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_671418A7006112B0C46D670B76F7DF4B> getAnonymousStructure_671418A7006112B0C46D670B76F7DF4B(@Param("filter") BurialPointInforEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("startTime") ZonedDateTime startTime, @Param("endTime") ZonedDateTime endTime, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_671418A7006112B0C46D670B76F7DF4B(@Param("filter") BurialPointInforEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("startTime") ZonedDateTime startTime, @Param("endTime") ZonedDateTime endTime, @Param("sort") String sort, @Param("order") String order); 

}
