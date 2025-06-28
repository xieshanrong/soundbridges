package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD; 
import org.apache.ibatis.annotations.Param; 
import com.defaulttenant.soundbridges.domain.entities.LCAPPermission; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6BA326473ABCE1D47D16FA8EDBA33335; 

public interface LCAPLoadPermissionManagementTableViewCustomizeServiceMapper {

List<AnonymousStructure_6BA326473ABCE1D47D16FA8EDBA33335> getAnonymousStructure_6BA326473ABCE1D47D16FA8EDBA33335(@Param("filter") LCAPPermission filter); 

List<AnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD> getAnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD(@Param("filter") LCAPPermission filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size); 

Long countAnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD(@Param("filter") LCAPPermission filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size); 

}
