package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5C2769E57B56CD97D18193E2F437588D; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetEvaluationReportCustomizeServiceMapper {

List<AnonymousStructure_5C2769E57B56CD97D18193E2F437588D> getAnonymousStructure_5C2769E57B56CD97D18193E2F437588D(@Param("readingMaterialCategoryId") Long readingMaterialCategoryId, @Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

List<AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E> getAnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E(@Param("ReportResultsMain") ReportResultsMainEntity ReportResultsMain); 

List<AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5> getAnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5(@Param("ReportResultsMain") ReportResultsMainEntity ReportResultsMain); 

}
