package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7758404A978E8009067789E39F1B8AD3; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface DelSessionListCustomizeServiceMapper {

List<AnonymousStructure_7758404A978E8009067789E39F1B8AD3> getAnonymousStructure_7758404A978E8009067789E39F1B8AD3(@Param("userid") String userid); 

}
