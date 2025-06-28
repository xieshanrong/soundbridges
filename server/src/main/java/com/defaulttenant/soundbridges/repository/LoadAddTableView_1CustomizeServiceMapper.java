package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD; 

public interface LoadAddTableView_1CustomizeServiceMapper {

List<AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD> getAnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD(@Param("filter") ReadingMaterialCategoryEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD(@Param("filter") ReadingMaterialCategoryEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
