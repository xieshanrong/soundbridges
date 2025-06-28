package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D99966CE0A06FAAEEADD3A36C43F7DFF; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetPerResMappingByPermissionIdCustomizeServiceMapper {

List<AnonymousStructure_D99966CE0A06FAAEEADD3A36C43F7DFF> getAnonymousStructure_D99966CE0A06FAAEEADD3A36C43F7DFF(@Param("permissionId") Long permissionId); 

}
