package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6F63874E5254098CE6BE239F4764C933; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface CreateCateNameCustomizeServiceMapper {

List<AnonymousStructure_6F63874E5254098CE6BE239F4764C933> getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

}
