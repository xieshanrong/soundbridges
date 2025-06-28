package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1C8D1250B6DC21B85363C7974FAD68BD; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetPermissionByRoleIdCustomizeServiceMapper {

List<AnonymousStructure_1C8D1250B6DC21B85363C7974FAD68BD> getAnonymousStructure_1C8D1250B6DC21B85363C7974FAD68BD(@Param("roleId") Long roleId); 

List<AnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD> getAnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD(@Param("rolePermissionMappingIdList") List<Long> rolePermissionMappingIdList); 

}
