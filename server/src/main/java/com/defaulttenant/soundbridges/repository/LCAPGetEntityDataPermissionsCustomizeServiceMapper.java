package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetEntityDataPermissionsCustomizeServiceMapper {

List<Long> getLong(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

List<AnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5> getAnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5(@Param("entityNames") List<String> entityNames, @Param("userRole") List<Long> userRole); 

}
