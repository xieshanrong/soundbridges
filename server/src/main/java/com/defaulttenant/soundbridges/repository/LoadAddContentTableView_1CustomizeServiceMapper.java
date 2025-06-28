package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import org.apache.ibatis.annotations.Param; 

public interface LoadAddContentTableView_1CustomizeServiceMapper {

List<AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD> getAnonymousStructure_ABB4C4D44240C031A5892661521ACBAD(@Param("filter") MaterialDetailEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_ABB4C4D44240C031A5892661521ACBAD(@Param("filter") MaterialDetailEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
