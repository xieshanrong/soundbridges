package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9380A93654C063943CCD6F0C0A509392; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GenerateVerificationCodeCustomizeServiceMapper {

List<Long> getSql1(@Param("userid") String userid); 

List<AnonymousStructure_9380A93654C063943CCD6F0C0A509392> getAnonymousStructure_9380A93654C063943CCD6F0C0A509392(@Param("userid") String userid); 

List<String> getSql2(@Param("materialConfigId") String materialConfigId); 

}
