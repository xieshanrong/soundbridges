package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.QuickCateContentEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadQuickContentTableView_Co_1CustomizeServiceMapper {

List<AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF> getAnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF(@Param("filter") QuickCateContentEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF(@Param("filter") QuickCateContentEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
