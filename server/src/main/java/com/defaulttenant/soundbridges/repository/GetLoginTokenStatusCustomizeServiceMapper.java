package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetLoginTokenStatusCustomizeServiceMapper {

List<AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5> getAnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5(@Param("currDateTime") ZonedDateTime currDateTime, @Param("userId") String userId); 

}
