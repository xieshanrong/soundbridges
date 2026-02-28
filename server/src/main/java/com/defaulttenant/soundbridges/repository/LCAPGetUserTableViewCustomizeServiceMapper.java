package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_793EABBAF3E3073D6A1616649B174E9C; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetUserTableViewCustomizeServiceMapper {

List<AnonymousStructure_793EABBAF3E3073D6A1616649B174E9C> getAnonymousStructure_793EABBAF3E3073D6A1616649B174E9C(@Param("filter") LCAPUser filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size); 

Long countAnonymousStructure_793EABBAF3E3073D6A1616649B174E9C(@Param("filter") LCAPUser filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size); 

}
