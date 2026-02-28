package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E567A3002B3B9002ECDB45BA330722AB; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface QueryLatestReadCustomizeServiceMapper {

List<AnonymousStructure_E567A3002B3B9002ECDB45BA330722AB> getAnonymousStructure_E567A3002B3B9002ECDB45BA330722AB(@Param("id") Long id, @Param("userid") String userid); 

}
