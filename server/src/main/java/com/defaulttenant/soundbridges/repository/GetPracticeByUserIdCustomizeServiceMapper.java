package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9005ECF93EE5718CB9242E631086B05B; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetPracticeByUserIdCustomizeServiceMapper {

List<AnonymousStructure_9005ECF93EE5718CB9242E631086B05B> getAnonymousStructure_9005ECF93EE5718CB9242E631086B05B(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

}
