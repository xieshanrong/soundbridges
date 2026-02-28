package com.defaulttenant.soundbridges.repository; 

import org.apache.ibatis.annotations.Param; 

public interface CurrentUserExistWhiteListCustomizeServiceMapper {

Long getSql1(@Param("phone") String phone); 

}
