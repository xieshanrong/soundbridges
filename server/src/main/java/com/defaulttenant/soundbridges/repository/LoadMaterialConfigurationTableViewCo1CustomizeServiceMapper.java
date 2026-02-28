package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_86D01A496516582F6D2FA6095787E8B4; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadMaterialConfigurationTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_86D01A496516582F6D2FA6095787E8B4> getAnonymousStructure_86D01A496516582F6D2FA6095787E8B4(@Param("filter") SoundMaterialConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_86D01A496516582F6D2FA6095787E8B4(@Param("filter") SoundMaterialConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
