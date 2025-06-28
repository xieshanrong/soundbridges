package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C320F64FFAC1D657E9089ED51D519363; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetRowRuleByDataPermissionIdCustomizeServiceMapper {

List<AnonymousStructure_C320F64FFAC1D657E9089ED51D519363> getAnonymousStructure_C320F64FFAC1D657E9089ED51D519363(@Param("dataPermissionId") Long dataPermissionId); 

}
