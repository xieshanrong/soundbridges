package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE; 
import org.apache.ibatis.annotations.Param; 

public interface GetTemplateurlByCurTempalteIdCustomizeServiceMapper {

List<AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE> getAnonymousStructure_30DC60AF19FD05A52A3719624899EAFE(@Param("curTempalteId") String curTempalteId); 

}
