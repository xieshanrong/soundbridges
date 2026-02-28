package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_09225BA22E511F711273769FF96852D8; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0A129AE3CE60F1D6F3DFFF80C77AAEAF; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetUserNotificationStatusCustomizeServiceMapper {

List<AnonymousStructure_09225BA22E511F711273769FF96852D8> getAnonymousStructure_09225BA22E511F711273769FF96852D8(); 

List<AnonymousStructure_0A129AE3CE60F1D6F3DFFF80C77AAEAF> getAnonymousStructure_0A129AE3CE60F1D6F3DFFF80C77AAEAF(@Param("userId") String userId, @Param("taskId") Long taskId); 

}
