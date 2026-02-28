package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C39ED7CEC5487479E2775D92C703BD66; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface DelContentListCustomizeServiceMapper {

List<AnonymousStructure_C39ED7CEC5487479E2775D92C703BD66> getAnonymousStructure_C39ED7CEC5487479E2775D92C703BD66(@Param("dId") Long dId); 

}
