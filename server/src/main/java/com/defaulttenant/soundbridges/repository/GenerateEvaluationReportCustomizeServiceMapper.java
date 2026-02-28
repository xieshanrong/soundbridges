package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0903F75181834EA738590D5E27725CA6; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GenerateEvaluationReportCustomizeServiceMapper {

List<AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E> getSql1(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("readingMaterialCategoryId") Long readingMaterialCategoryId); 

List<AnonymousStructure_0903F75181834EA738590D5E27725CA6> getAnonymousStructure_0903F75181834EA738590D5E27725CA6(@Param("queryPram") List<Long> queryPram); 

}
