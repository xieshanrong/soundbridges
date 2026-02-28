package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0481B806CBDD1EED1F21958553624279; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6F63874E5254098CE6BE239F4764C933; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C39ED7CEC5487479E2775D92C703BD66; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface QueryUserIdTimeCustomizeServiceMapper {

List<AnonymousStructure_0481B806CBDD1EED1F21958553624279> getAnonymousStructure_0481B806CBDD1EED1F21958553624279(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

List<AnonymousStructure_C39ED7CEC5487479E2775D92C703BD66> getAnonymousStructure_C39ED7CEC5487479E2775D92C703BD66(@Param("mId") Long mId); 

List<AnonymousStructure_6F63874E5254098CE6BE239F4764C933> getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(@Param("obj") MaterialDetailEntity obj); 

}
