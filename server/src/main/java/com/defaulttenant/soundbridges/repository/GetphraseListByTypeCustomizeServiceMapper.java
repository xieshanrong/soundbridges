package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.enumeration.PhraseTypeEnum; 
import org.apache.ibatis.annotations.Param; 

public interface GetphraseListByTypeCustomizeServiceMapper {

List<AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421> getAnonymousStructure_D457FC1418209B77ECBF475BCAD4F421(@Param("type") PhraseTypeEnum type); 

}
