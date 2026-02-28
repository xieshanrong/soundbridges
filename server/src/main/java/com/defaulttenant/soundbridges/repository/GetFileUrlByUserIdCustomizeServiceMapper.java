package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_76F5ECC44523831A3D59B902B712312B; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_CA5EE3FF4E762A38261B57CDA3378E8B; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetFileUrlByUserIdCustomizeServiceMapper {

List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(@Param("taskSecondId") Long taskSecondId, @Param("userId") String userId); 

List<AnonymousStructure_CA5EE3FF4E762A38261B57CDA3378E8B> getSql1(@Param("materialDetailId") Long materialDetailId, @Param("userId") String userId); 

List<AnonymousStructure_76F5ECC44523831A3D59B902B712312B> getSql2(@Param("idListInt") List<Long> idListInt, @Param("userId") String userId); 

}
