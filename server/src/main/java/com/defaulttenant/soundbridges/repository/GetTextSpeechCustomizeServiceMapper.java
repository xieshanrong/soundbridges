package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetTextSpeechCustomizeServiceMapper {

List<AnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287> getAnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287(@Param("uuid") String uuid); 

}
