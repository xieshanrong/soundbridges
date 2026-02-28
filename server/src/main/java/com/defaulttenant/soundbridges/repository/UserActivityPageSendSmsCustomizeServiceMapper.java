package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface UserActivityPageSendSmsCustomizeServiceMapper {

List<String> getSql1(@Param("userId") String userId); 

String getSql2(@Param("userId") String userId); 

}
