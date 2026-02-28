package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C1B33B5C38A667CD7DA74841C0965267; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetLoginInfoRoleCustomizeServiceMapper {

List<AnonymousStructure_C1B33B5C38A667CD7DA74841C0965267> getAnonymousStructure_C1B33B5C38A667CD7DA74841C0965267(@Param("userId") String userId); 

}
