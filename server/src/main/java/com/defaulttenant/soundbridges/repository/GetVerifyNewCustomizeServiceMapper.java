package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AA88E787C051FE2AABF408DA03B3B8A9; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetVerifyNewCustomizeServiceMapper {

List<AnonymousStructure_AA88E787C051FE2AABF408DA03B3B8A9> getAnonymousStructure_AA88E787C051FE2AABF408DA03B3B8A9(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

}
