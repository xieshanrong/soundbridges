package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421; 
import com.defaulttenant.soundbridges.domain.enumeration.SelfDirectedPracticeTypeEnum; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetphraseListByType1CustomizeServiceMapper {

List<AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421> getAnonymousStructure_D457FC1418209B77ECBF475BCAD4F421(@Param("type") SelfDirectedPracticeTypeEnum type); 

}
