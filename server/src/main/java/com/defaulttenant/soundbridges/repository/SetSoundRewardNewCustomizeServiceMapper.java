package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CACD5355A1D182591C8B4B78879C230; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface SetSoundRewardNewCustomizeServiceMapper {

List<AnonymousStructure_6CACD5355A1D182591C8B4B78879C230> getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(@Param("userId") String userId); 

List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(@Param("materialConfigId") String materialConfigId, @Param("userId") String userId, @Param("taskId") Long taskId); 

SoundRewardEntity getSql1(@Param("materialConfigId") String materialConfigId, @Param("userId") String userId, @Param("taskId") Long taskId); 

}
