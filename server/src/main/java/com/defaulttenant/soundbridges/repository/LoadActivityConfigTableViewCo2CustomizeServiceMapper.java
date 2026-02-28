package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundActivityEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadActivityConfigTableViewCo2CustomizeServiceMapper {

List<AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32> getAnonymousStructure_209C26CB6D7D2328C933E2D41C590C32(@Param("filter") SoundActivityEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_209C26CB6D7D2328C933E2D41C590C32(@Param("filter") SoundActivityEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
