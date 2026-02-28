package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SysDictGroupEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_581F4B07E48163B810A540AA11794EA5; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadSysDictConfigTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_581F4B07E48163B810A540AA11794EA5> getAnonymousStructure_581F4B07E48163B810A540AA11794EA5(@Param("filter") SysDictGroupEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_581F4B07E48163B810A540AA11794EA5(@Param("filter") SysDictGroupEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
