package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SysDictGroupEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_581F4B07E48163B810A540AA11794EA5; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface SysDictGroupCreateUpdateCustomizeServiceMapper {

List<AnonymousStructure_581F4B07E48163B810A540AA11794EA5> getAnonymousStructure_581F4B07E48163B810A540AA11794EA5(@Param("sysDictGroup") SysDictGroupEntity sysDictGroup); 

List<AnonymousStructure_581F4B07E48163B810A540AA11794EA5> getAnonymousStructure_581F4B07E48163B810A540AA11794EA51(@Param("sysDictGroup") SysDictGroupEntity sysDictGroup); 

}
