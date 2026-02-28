package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetReportResultsMainCustomizeServiceMapper {

List<AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1> getAnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1(@Param("readingMaterialCategoryId") Long readingMaterialCategoryId, @Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

}
