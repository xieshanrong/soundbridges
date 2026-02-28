package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface CheckTempTokenCustomizeServiceMapper {

List<AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5> getAnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5(@Param("userId") String userId, @Param("token") String token); 

}
