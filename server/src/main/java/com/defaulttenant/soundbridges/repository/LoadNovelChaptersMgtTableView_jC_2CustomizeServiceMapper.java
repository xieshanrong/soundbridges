package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.NovelChaptersEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_649E948143876FEB26A5B8037A29C7CB; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadNovelChaptersMgtTableView_jC_2CustomizeServiceMapper {

List<AnonymousStructure_649E948143876FEB26A5B8037A29C7CB> getAnonymousStructure_649E948143876FEB26A5B8037A29C7CB(@Param("filter") NovelChaptersEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_649E948143876FEB26A5B8037A29C7CB(@Param("filter") NovelChaptersEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
