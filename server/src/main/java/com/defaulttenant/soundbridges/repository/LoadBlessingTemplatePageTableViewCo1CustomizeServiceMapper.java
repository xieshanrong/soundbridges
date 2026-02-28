package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.BlessingTemplateEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_310432043DFE8BC77AECF00797773AB6; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadBlessingTemplatePageTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_310432043DFE8BC77AECF00797773AB6> getAnonymousStructure_310432043DFE8BC77AECF00797773AB6(@Param("filter") BlessingTemplateEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_310432043DFE8BC77AECF00797773AB6(@Param("filter") BlessingTemplateEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
