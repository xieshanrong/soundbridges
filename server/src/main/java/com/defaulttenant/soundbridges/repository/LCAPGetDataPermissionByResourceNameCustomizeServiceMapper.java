package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetDataPermissionByResourceNameCustomizeServiceMapper {

List<AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE> getAnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE(@Param("roleId") Long roleId, @Param("resourceName") String resourceName, @Param("resourceType") String resourceType); 

}
