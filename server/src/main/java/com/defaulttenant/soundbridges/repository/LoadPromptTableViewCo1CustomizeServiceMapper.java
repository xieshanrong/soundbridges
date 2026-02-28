package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundTaskDetailConfigEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ConfigTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadPromptTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991> getAnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991(@Param("filter") SoundTaskDetailConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("list") List<ConfigTypeEnum> list, @Param("order") String order); 

Long countAnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991(@Param("filter") SoundTaskDetailConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("list") List<ConfigTypeEnum> list, @Param("order") String order); 

}
