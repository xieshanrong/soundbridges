package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import org.apache.ibatis.annotations.Param; 

public interface GetUserInfoCustomizeServiceMapper {

LCAPUser getSql1(@Param("phone") String phone); 

}
