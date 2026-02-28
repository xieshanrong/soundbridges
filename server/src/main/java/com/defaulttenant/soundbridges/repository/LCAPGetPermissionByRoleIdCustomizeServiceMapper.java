package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2304164FD6AE076D32CF9BA45567EDAA; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetPermissionByRoleIdCustomizeServiceMapper {

List<AnonymousStructure_2304164FD6AE076D32CF9BA45567EDAA> getAnonymousStructure_2304164FD6AE076D32CF9BA45567EDAA(@Param("roleId") Long roleId); 

List<AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895> getAnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895(@Param("rolePermissionMappingIdList") List<Long> rolePermissionMappingIdList); 

}
