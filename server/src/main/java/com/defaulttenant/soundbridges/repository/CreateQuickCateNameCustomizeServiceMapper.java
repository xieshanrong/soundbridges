package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface CreateQuickCateNameCustomizeServiceMapper {

List<AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D> getAnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

}
