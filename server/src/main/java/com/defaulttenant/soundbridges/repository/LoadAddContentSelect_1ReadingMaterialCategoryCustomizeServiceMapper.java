package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import org.apache.ibatis.annotations.Param; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD; 

public interface LoadAddContentSelect_1ReadingMaterialCategoryCustomizeServiceMapper {

List<AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD> getAnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size); 

Long countAnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size); 

}
