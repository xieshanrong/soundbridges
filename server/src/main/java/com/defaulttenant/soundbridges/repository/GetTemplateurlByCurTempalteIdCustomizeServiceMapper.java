package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_837EA50927838D51F141F2946B57332B; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetTemplateurlByCurTempalteIdCustomizeServiceMapper {

List<AnonymousStructure_837EA50927838D51F141F2946B57332B> getAnonymousStructure_837EA50927838D51F141F2946B57332B(@Param("curTempalteId") String curTempalteId); 

}
