package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.MaterialRecordFrequencyEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadMaterialRecordFrequencyTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE> getAnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE(@Param("filter") MaterialRecordFrequencyEntity filter, @Param("categoryIdInt") Long categoryIdInt, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE(@Param("filter") MaterialRecordFrequencyEntity filter, @Param("categoryIdInt") Long categoryIdInt, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
