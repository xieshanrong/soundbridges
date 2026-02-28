package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetBrInfoByUserIdNewCustomizeServiceMapper {

List<AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8> getAnonymousStructure_9D129BD40911AE823B57E63CC466FAD8(@Param("userId") String userId); 

}
