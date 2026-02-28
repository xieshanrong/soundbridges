package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1392EE34756A65CE34E6937EC6676E39; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadWhiteListManagementSelectCo12FunctionIdConfigCustomizeServiceMapper {

List<AnonymousStructure_1392EE34756A65CE34E6937EC6676E39> getAnonymousStructure_1392EE34756A65CE34E6937EC6676E39(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size); 

Long countAnonymousStructure_1392EE34756A65CE34E6937EC6676E39(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size); 

}
