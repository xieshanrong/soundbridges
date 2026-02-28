package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6F63874E5254098CE6BE239F4764C933; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadAddTableView_1CustomizeServiceMapper {

List<AnonymousStructure_6F63874E5254098CE6BE239F4764C933> getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(@Param("filter") ReadingMaterialCategoryEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_6F63874E5254098CE6BE239F4764C933(@Param("filter") ReadingMaterialCategoryEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
