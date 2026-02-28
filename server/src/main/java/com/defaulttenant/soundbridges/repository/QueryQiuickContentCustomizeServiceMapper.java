package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface QueryQiuickContentCustomizeServiceMapper {

List<AnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3> getAnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3(@Param("cateId") Long cateId, @Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

}
