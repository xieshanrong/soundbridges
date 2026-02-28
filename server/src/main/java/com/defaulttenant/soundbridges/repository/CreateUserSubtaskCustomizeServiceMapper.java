package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_3902280CB54C9A0D6AEB966B85E2B903; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6F63874E5254098CE6BE239F4764C933; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C22C904A8FAD5510B2E71E3D009F89D8; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface CreateUserSubtaskCustomizeServiceMapper {

List<AnonymousStructure_C22C904A8FAD5510B2E71E3D009F89D8> getAnonymousStructure_C22C904A8FAD5510B2E71E3D009F89D8(@Param("userid") String userid); 

List<AnonymousStructure_3902280CB54C9A0D6AEB966B85E2B903> getAnonymousStructure_3902280CB54C9A0D6AEB966B85E2B903(@Param("materialId") String materialId, @Param("userid") String userid); 

List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(@Param("materialId") String materialId, @Param("userid") String userid, @Param("taskId") Long taskId); 

List<AnonymousStructure_6F63874E5254098CE6BE239F4764C933> getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(@Param("materialIdInt") Long materialIdInt); 

List<AnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE> getAnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE(@Param("taskId") Long taskId); 

List<AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE> getAnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE(@Param("materialIdInt") Long materialIdInt, @Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

List<Boolean> getSql1(@Param("materialIdInt") Long materialIdInt); 

Long getSql2(@Param("userid") String userid); 

Long getSql3(@Param("userid") String userid); 

Long getSql4(@Param("userid") String userid); 

List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F41(@Param("userid") String userid); 

}
