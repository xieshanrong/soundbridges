package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A93B1AE06DE176675E861B65F79B9E00; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetCateContentCustomizeServiceMapper {

List<AnonymousStructure_A93B1AE06DE176675E861B65F79B9E00> getAnonymousStructure_A93B1AE06DE176675E861B65F79B9E00(@Param("id") Long id, @Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

}
