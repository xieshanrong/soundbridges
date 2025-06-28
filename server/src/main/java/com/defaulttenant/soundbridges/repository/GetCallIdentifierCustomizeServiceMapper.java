package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_58DA9706F91775903B6422D7209DA239; 
import org.apache.ibatis.annotations.Param; 

public interface GetCallIdentifierCustomizeServiceMapper {

List<AnonymousStructure_58DA9706F91775903B6422D7209DA239> getAnonymousStructure_58DA9706F91775903B6422D7209DA239(@Param("callIdentifier") String callIdentifier); 

}
