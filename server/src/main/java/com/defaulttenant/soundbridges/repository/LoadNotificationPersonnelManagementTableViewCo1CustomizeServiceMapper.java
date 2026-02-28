package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundNotificationPersonnelListEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadNotificationPersonnelManagementTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862> getAnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862(@Param("filter") SoundNotificationPersonnelListEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862(@Param("filter") SoundNotificationPersonnelListEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
