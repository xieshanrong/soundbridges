package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.QrCodeShareEntity; 
import org.apache.ibatis.annotations.Param; 

public interface GetQrCodeUrlCustomizeServiceMapper {

QrCodeShareEntity getSql1(@Param("uuid") String uuid); 

}
