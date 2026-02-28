package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetEntityDataPermissionsCustomizeServiceMapper {

List<Long> getLong(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

List<AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE> getAnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE(@Param("entityNames") List<String> entityNames, @Param("userRole") List<Long> userRole); 

}
