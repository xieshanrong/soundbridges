package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B5031BE337A8E75F153A8EDD97EDE05B; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import org.apache.ibatis.annotations.Param; 

public interface DelUserInfoCustomizeServiceMapper {

List<AnonymousStructure_B5031BE337A8E75F153A8EDD97EDE05B> getAnonymousStructure_B5031BE337A8E75F153A8EDD97EDE05B(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

}
