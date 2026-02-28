package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.NovelContentEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadNovelContentMgtTableView_jC_2CustomizeServiceMapper {

List<AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3> getAnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3(@Param("filter") NovelContentEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3(@Param("filter") NovelContentEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
