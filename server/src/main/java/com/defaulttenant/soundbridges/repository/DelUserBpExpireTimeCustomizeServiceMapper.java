package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0A129AE3CE60F1D6F3DFFF80C77AAEAF; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface DelUserBpExpireTimeCustomizeServiceMapper {

List<AnonymousStructure_0A129AE3CE60F1D6F3DFFF80C77AAEAF> getAnonymousStructure_0A129AE3CE60F1D6F3DFFF80C77AAEAF(@Param("currentUser") ZonedDateTime currentUser); 

}
