package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.QuickCateEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadQuickwordTableView_Co_1CustomizeServiceMapper {

List<AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D> getAnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D(@Param("filter") QuickCateEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D(@Param("filter") QuickCateEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
