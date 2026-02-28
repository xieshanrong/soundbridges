package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5B51257590EE21FE910F722DD918D1CB; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetActivityHeadCustomizeServiceMapper {

List<AnonymousStructure_5B51257590EE21FE910F722DD918D1CB> getAnonymousStructure_5B51257590EE21FE910F722DD918D1CB(@Param("activityId") Long activityId); 

}
