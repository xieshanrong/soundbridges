package com.defaulttenant.soundbridges.repository; 

import java.time.ZonedDateTime; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_77099D2E65E5815F41E8F5A3D2D84138; 
import org.apache.ibatis.annotations.Param; 

public interface ExpireTimeCustomizeServiceMapper {

List<AnonymousStructure_77099D2E65E5815F41E8F5A3D2D84138> getAnonymousStructure_77099D2E65E5815F41E8F5A3D2D84138(@Param("nowTime") ZonedDateTime nowTime); 

}
