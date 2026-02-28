package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8204A5604FF5F60A0FA405EF1FFC2BE9; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D604088C3096F8F6545B2990C573BF7C; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetTaskProgressCustomizeServiceMapper {

List<AnonymousStructure_8204A5604FF5F60A0FA405EF1FFC2BE9> getSql1(@Param("activityId") Long activityId, @Param("userid") String userid); 

List<AnonymousStructure_D604088C3096F8F6545B2990C573BF7C> getSql2(@Param("userid") String userid, @Param("taskId") Long taskId); 

}
