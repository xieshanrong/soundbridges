package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetDataPermissionIdByRoleIdCustomizeServiceMapper {

List<AnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5> getAnonymousStructure_B347BE96D1C3E30B743C7EF6D26982A5(@Param("roleId") Long roleId); 

}
