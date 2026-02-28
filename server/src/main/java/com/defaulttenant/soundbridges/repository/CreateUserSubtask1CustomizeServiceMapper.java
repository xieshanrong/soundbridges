package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_3902280CB54C9A0D6AEB966B85E2B903; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6F63874E5254098CE6BE239F4764C933; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface CreateUserSubtask1CustomizeServiceMapper {

List<AnonymousStructure_3902280CB54C9A0D6AEB966B85E2B903> getAnonymousStructure_3902280CB54C9A0D6AEB966B85E2B903(@Param("materialId") String materialId, @Param("userid") String userid); 

List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(@Param("materialId") String materialId, @Param("userid") String userid, @Param("taskId") Long taskId); 

List<AnonymousStructure_6F63874E5254098CE6BE239F4764C933> getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(@Param("materialIdInt") Long materialIdInt); 

List<AnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE> getAnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE(@Param("taskId") Long taskId); 

}
