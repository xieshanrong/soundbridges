package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_327A5566C2427BF398E17DC98C1E2844; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetCateNearReadCustomizeServiceMapper {

List<AnonymousStructure_327A5566C2427BF398E17DC98C1E2844> getAnonymousStructure_327A5566C2427BF398E17DC98C1E2844(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("cId") Long cId); 

}
