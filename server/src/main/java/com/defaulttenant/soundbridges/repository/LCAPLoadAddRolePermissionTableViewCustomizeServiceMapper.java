package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9D03344DB7AB35A991C54E50A80AE1F9; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPLoadAddRolePermissionTableViewCustomizeServiceMapper {

List<AnonymousStructure_9D03344DB7AB35A991C54E50A80AE1F9> getAnonymousStructure_9D03344DB7AB35A991C54E50A80AE1F9(@Param("roleId") Long roleId); 

List<AnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD> getAnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD(@Param("permissionIdList") List<Long> permissionIdList, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD(@Param("permissionIdList") List<Long> permissionIdList, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
