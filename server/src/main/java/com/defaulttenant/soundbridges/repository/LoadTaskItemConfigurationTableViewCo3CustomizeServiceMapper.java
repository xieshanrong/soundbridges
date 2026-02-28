package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadTaskItemConfigurationTableViewCo3CustomizeServiceMapper {

List<AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8> getAnonymousStructure_21F562AD3D004ACD4863B219F4F403C8(@Param("filter") SoundTaskConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_21F562AD3D004ACD4863B219F4F403C8(@Param("filter") SoundTaskConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
