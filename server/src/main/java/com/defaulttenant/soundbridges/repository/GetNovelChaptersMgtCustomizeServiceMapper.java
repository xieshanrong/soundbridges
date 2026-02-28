package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1DD39FE63E19093105C074B902335D29; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7A5C3BE553991415E60723AFF3CCA678; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetNovelChaptersMgtCustomizeServiceMapper {

List<AnonymousStructure_7A5C3BE553991415E60723AFF3CCA678> getSql1(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("id") Long id); 

List<AnonymousStructure_1DD39FE63E19093105C074B902335D29> getAnonymousStructure_1DD39FE63E19093105C074B902335D29(@Param("id") Long id, @Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

}
