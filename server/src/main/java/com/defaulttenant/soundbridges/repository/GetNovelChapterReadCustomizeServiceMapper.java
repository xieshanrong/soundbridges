package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1AFDE41899B609758CEE0F8E43277CE1; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetNovelChapterReadCustomizeServiceMapper {

List<AnonymousStructure_1AFDE41899B609758CEE0F8E43277CE1> getAnonymousStructure_1AFDE41899B609758CEE0F8E43277CE1(@Param("novelChapterId") Long novelChapterId, @Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

}
