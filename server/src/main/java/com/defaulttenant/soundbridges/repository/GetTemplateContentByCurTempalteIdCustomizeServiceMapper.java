package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081; 
import org.apache.ibatis.annotations.Param; 

public interface GetTemplateContentByCurTempalteIdCustomizeServiceMapper {

List<AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081> getAnonymousStructure_6818B345DFAAE4F5A467698E72CBE081(@Param("curTempalteId") String curTempalteId); 

}
