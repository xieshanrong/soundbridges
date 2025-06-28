package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeServiceMapper {

List<Long> getLong(@Param("permissionId") Long permissionId, @Param("roleId") Long roleId); 

}
