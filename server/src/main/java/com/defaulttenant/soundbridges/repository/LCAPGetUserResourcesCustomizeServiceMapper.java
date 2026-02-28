package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_04D97651AC6C67777329E3E102287FC7; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetUserResourcesCustomizeServiceMapper {

List<AnonymousStructure_04D97651AC6C67777329E3E102287FC7> getAnonymousStructure_04D97651AC6C67777329E3E102287FC7(@Param("userId") String userId); 

}
