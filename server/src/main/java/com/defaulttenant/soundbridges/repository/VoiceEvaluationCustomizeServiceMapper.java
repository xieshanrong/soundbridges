package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.MaterialRecordFrequencyEntity; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import org.apache.ibatis.annotations.Param; 

public interface VoiceEvaluationCustomizeServiceMapper {

MaterialRecordFrequencyEntity getSql1(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("materialId") String materialId); 

MaterialRecordFrequencyEntity getSql2(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("targetId") String targetId); 

}
