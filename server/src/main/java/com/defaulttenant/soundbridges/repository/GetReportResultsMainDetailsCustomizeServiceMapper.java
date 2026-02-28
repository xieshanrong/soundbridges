package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetReportResultsMainDetailsCustomizeServiceMapper {

List<AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E> getAnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E(@Param("reportResultsMainId") Long reportResultsMainId); 

List<AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5> getAnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5(@Param("reportResultsMainId") Long reportResultsMainId); 

}
