package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import org.apache.ibatis.annotations.Param; 

public interface IsExistsUserInfoCustomizeServiceMapper {

LCAPUser getSql1(@Param("phone") String phone); 

}
