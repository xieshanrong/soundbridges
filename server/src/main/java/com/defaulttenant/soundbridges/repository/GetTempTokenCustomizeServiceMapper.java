package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetTempTokenCustomizeServiceMapper {

List<AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5> getAnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5(@Param("dateTime") ZonedDateTime dateTime, @Param("userParam") SoundBridgesTempTokenEntity userParam); 

}
