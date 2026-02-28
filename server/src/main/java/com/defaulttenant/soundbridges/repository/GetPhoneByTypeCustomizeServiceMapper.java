package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.enumeration.CallPhoneTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetPhoneByTypeCustomizeServiceMapper {

List<AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D> getAnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D(@Param("type") CallPhoneTypeEnum type); 

}
