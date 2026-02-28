package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface RefreshTokenScheduledtasksCustomizeServiceMapper {

List<AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A> getAnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A(@Param("expTime") ZonedDateTime expTime); 

}
