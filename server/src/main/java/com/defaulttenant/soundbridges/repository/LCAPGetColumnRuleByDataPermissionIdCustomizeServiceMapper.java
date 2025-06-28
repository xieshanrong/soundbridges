package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E968FE724CCB8A09F4B61C06FD779FA5; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetColumnRuleByDataPermissionIdCustomizeServiceMapper {

List<AnonymousStructure_E968FE724CCB8A09F4B61C06FD779FA5> getAnonymousStructure_E968FE724CCB8A09F4B61C06FD779FA5(@Param("dataPermissionId") Long dataPermissionId); 

}
