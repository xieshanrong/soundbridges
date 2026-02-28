package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.enumeration.TaskProgressStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7DBFAFA163BF982885CE167662EB218; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface AutomaticTrainingCustomizeServiceMapper {

Long getSql1(@Param("userid") String userid); 

Long getSql2(@Param("userid") String userid); 

List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(@Param("userid") String userid); 

List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(@Param("userid") String userid); 

List<TaskProgressStatusEnum> getTaskProgressStatus(@Param("userid") String userid); 

}
