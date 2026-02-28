package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C1B33B5C38A667CD7DA74841C0965267; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface DelUserInfoCustomizeServiceMapper {

List<AnonymousStructure_C1B33B5C38A667CD7DA74841C0965267> getAnonymousStructure_C1B33B5C38A667CD7DA74841C0965267(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

}
