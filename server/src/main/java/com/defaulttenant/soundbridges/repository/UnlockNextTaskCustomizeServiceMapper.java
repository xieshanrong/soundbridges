package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9A772202F3E9E0A21CBA4A703CFD7A32; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_BD601310C4A0C35E745EB9868281F485; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface UnlockNextTaskCustomizeServiceMapper {

List<AnonymousStructure_9A772202F3E9E0A21CBA4A703CFD7A32> getAnonymousStructure_9A772202F3E9E0A21CBA4A703CFD7A32(@Param("userid") String userid, @Param("taskId") Long taskId); 

List<AnonymousStructure_BD601310C4A0C35E745EB9868281F485> getSql1(@Param("userid") String userid, @Param("taskId") Long taskId); 

}
