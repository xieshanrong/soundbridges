package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6F63874E5254098CE6BE239F4764C933; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GenerateCateAndContentCustomizeServiceMapper {

List<AnonymousStructure_6F63874E5254098CE6BE239F4764C933> getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(@Param("userid") String userid); 

List<AnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE> getAnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE(); 

List<AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F> getSql1(); 

List<AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F> getSql2(); 

}
