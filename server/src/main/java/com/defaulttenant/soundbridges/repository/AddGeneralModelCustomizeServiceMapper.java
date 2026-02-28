package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface AddGeneralModelCustomizeServiceMapper {

List<AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6> getAnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6(@Param("taskId") String taskId); 

}
