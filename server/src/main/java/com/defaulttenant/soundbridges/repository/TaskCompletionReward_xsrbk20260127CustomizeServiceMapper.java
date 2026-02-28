package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CACD5355A1D182591C8B4B78879C230; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9B3C045892B374DAEB91CC77201B55BD; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A08728781080BA0EB11666ECF73192C4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E92A14D0F246450D62B05758F4982B75; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface TaskCompletionReward_xsrbk20260127CustomizeServiceMapper {

List<AnonymousStructure_6CACD5355A1D182591C8B4B78879C230> getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

List<AnonymousStructure_A08728781080BA0EB11666ECF73192C4> getAnonymousStructure_A08728781080BA0EB11666ECF73192C4(@Param("UserEnrollment") UserEnrollmentEntity UserEnrollment); 

List<AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788> getAnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788(@Param("UserEnrollment") UserEnrollmentEntity UserEnrollment); 

List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(@Param("materialConfigId") String materialConfigId, @Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("taskId") Long taskId); 

List<AnonymousStructure_E92A14D0F246450D62B05758F4982B75> getAnonymousStructure_E92A14D0F246450D62B05758F4982B75(@Param("materialConfigId") String materialConfigId, @Param("userId") String userId, @Param("taskId") Long taskId); 

List<AnonymousStructure_9B3C045892B374DAEB91CC77201B55BD> getAnonymousStructure_9B3C045892B374DAEB91CC77201B55BD(@Param("UserEnrollment") UserEnrollmentEntity UserEnrollment); 

}
