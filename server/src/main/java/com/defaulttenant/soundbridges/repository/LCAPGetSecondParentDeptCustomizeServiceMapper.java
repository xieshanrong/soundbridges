package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FF3D47421C85AD91C2FDAE6821984202; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetSecondParentDeptCustomizeServiceMapper {

List<AnonymousStructure_FF3D47421C85AD91C2FDAE6821984202> getAnonymousStructure_FF3D47421C85AD91C2FDAE6821984202(@Param("deptId") String deptId); 

}
