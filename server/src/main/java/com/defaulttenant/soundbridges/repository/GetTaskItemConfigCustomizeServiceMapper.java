package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetTaskItemConfigCustomizeServiceMapper {

List<AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9> getSql1(@Param("activityId") Long activityId); 

}
