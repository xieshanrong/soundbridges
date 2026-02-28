package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_106DC1985BE85178366F7823C3B7C7A5; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetTemplateContentByCurTempalteIdCustomizeServiceMapper {

List<AnonymousStructure_106DC1985BE85178366F7823C3B7C7A5> getAnonymousStructure_106DC1985BE85178366F7823C3B7C7A5(@Param("curTempalteId") String curTempalteId); 

}
