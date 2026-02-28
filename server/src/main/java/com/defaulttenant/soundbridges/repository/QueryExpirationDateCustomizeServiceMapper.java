package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7255863007C8A9A37CF12371385685B6; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface QueryExpirationDateCustomizeServiceMapper {

List<AnonymousStructure_7255863007C8A9A37CF12371385685B6> getAnonymousStructure_7255863007C8A9A37CF12371385685B6(@Param("aesStr") String aesStr); 

}
