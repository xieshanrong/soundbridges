package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetVoiceEvaluationContentCustomizeServiceMapper {

Long getSql1(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("materialTypeId") String materialTypeId); 

List<AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF> getAnonymousStructure_C28EA652552D149CCF9D0156E3E130EF(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

List<AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E> getSql2(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("readingMaterialCategoryIdList") List<Long> readingMaterialCategoryIdList); 

List<AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E> getSql3(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("ReadingMaterialCategoryId") Long ReadingMaterialCategoryId); 

}
