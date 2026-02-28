package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.enumeration.ConfigTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_EA8E84B90931F9D65F242FD3E86CC05D; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetPromptCustomizeServiceMapper {

List<String> getSql1(@Param("type") ConfigTypeEnum type); 

List<AnonymousStructure_EA8E84B90931F9D65F242FD3E86CC05D> getAnonymousStructure_EA8E84B90931F9D65F242FD3E86CC05D(@Param("item") String item, @Param("type") ConfigTypeEnum type); 

}
