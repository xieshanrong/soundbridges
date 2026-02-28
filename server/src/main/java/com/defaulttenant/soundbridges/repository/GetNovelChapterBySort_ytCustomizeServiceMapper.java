package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_649E948143876FEB26A5B8037A29C7CB; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetNovelChapterBySort_ytCustomizeServiceMapper {

List<AnonymousStructure_649E948143876FEB26A5B8037A29C7CB> getAnonymousStructure_649E948143876FEB26A5B8037A29C7CB(@Param("chapterId") Long chapterId, @Param("sort") String sort); 

}
