package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_EDC539E60D8D63E067FE428947E2C700; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface VerifyCodeLatestCustomizeServiceMapper {

List<AnonymousStructure_EDC539E60D8D63E067FE428947E2C700> getAnonymousStructure_EDC539E60D8D63E067FE428947E2C700(@Param("type") String type, @Param("userid") String userid); 

}
