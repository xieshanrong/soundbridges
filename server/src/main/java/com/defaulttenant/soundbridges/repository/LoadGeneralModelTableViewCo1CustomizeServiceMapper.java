package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundGeneralModelEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadGeneralModelTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6> getAnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6(@Param("filter") SoundGeneralModelEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6(@Param("filter") SoundGeneralModelEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
