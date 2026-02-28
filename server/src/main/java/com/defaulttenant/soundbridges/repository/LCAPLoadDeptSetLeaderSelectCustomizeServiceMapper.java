package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPLoadDeptSetLeaderSelectCustomizeServiceMapper {

List<AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844> getAnonymousStructure_A4435D91E046C17D35D7B07D19FAA844(@Param("filter") String filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("deptId") String deptId); 

Long countAnonymousStructure_A4435D91E046C17D35D7B07D19FAA844(@Param("filter") String filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("deptId") String deptId); 

}
