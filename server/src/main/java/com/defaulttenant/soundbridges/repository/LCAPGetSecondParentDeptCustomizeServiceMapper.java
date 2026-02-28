package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetSecondParentDeptCustomizeServiceMapper {

List<AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD> getAnonymousStructure_F9E505C142A6B2F09987EA516634F5CD(@Param("deptId") String deptId); 

}
