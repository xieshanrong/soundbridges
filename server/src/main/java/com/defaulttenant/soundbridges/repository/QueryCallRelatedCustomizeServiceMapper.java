package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.CallRelReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface QueryCallRelatedCustomizeServiceMapper {

List<AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735> getAnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735(@Param("vo") CallRelReqStructure vo); 

}
