package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundTaskDetailConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadTaskItemDetailConfigurationTableViewCo3CustomizeServiceMapper {

List<AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D> getAnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D(@Param("filter") SoundTaskDetailConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D(@Param("filter") SoundTaskDetailConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
