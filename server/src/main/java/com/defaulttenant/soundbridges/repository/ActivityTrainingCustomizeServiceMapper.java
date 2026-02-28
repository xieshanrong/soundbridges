package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface ActivityTrainingCustomizeServiceMapper {

List<String> getSql1(@Param("userid") String userid); 

}
