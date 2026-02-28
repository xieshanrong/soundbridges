package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_BD601310C4A0C35E745EB9868281F485; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface UnlockTaskTwoCustomizeServiceMapper {

List<AnonymousStructure_BD601310C4A0C35E745EB9868281F485> getSql1(@Param("userid") String userid); 

}
