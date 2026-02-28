package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadAddContentSelect_1ReadingMaterialCategoryCustomizeServiceMapper {

List<AnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5> getAnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("filterText") String filterText); 

Long countAnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("filterText") String filterText); 

}
