package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.QuickCateContentEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadQuickContentTableView_Co_2CustomizeServiceMapper {

List<AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A> getAnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A(@Param("filter") QuickCateContentEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A(@Param("filter") QuickCateContentEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
