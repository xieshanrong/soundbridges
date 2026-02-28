package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.enumeration.TaskProgressStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_407E7CF4831F155AACBA2FC65827F0DB; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface CreateUserSubtaskForTaskOneCustomizeServiceMapper {

List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(@Param("taskIdInt") Long taskIdInt, @Param("userid") String userid); 

List<AnonymousStructure_407E7CF4831F155AACBA2FC65827F0DB> getSql1(@Param("taskIdInt") Long taskIdInt); 

List<TaskProgressStatusEnum> getSql2(@Param("materialCategoryId") Long materialCategoryId, @Param("userid") String userid); 

}
