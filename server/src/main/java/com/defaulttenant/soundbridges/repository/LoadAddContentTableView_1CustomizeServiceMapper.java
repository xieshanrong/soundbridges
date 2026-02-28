package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_15666B645C786AEF0F6313CBBA53889B; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadAddContentTableView_1CustomizeServiceMapper {

List<AnonymousStructure_15666B645C786AEF0F6313CBBA53889B> getAnonymousStructure_15666B645C786AEF0F6313CBBA53889B(@Param("filter") MaterialDetailEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("category") MaterTypeEnum category, @Param("uerId") String uerId, @Param("order") String order); 

Long countAnonymousStructure_15666B645C786AEF0F6313CBBA53889B(@Param("filter") MaterialDetailEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("category") MaterTypeEnum category, @Param("uerId") String uerId, @Param("order") String order); 

}
