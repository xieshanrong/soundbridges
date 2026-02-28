package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.RegistrationEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadRegistrationTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED> getAnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED(@Param("filter") RegistrationEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED(@Param("filter") RegistrationEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
