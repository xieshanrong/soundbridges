package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetCreateTempTokenByAESCustomizeServiceMapper {

List<SoundBridgesTempTokenEntity> getSql1(@Param("tempToken") SoundBridgesTempTokenEntity tempToken); 

}
