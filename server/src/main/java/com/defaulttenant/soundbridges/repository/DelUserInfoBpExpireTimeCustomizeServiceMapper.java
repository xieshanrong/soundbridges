package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1995E58320A215C854EE83D1ECFF21A4; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface DelUserInfoBpExpireTimeCustomizeServiceMapper {

List<AnonymousStructure_1995E58320A215C854EE83D1ECFF21A4> getAnonymousStructure_1995E58320A215C854EE83D1ECFF21A4(@Param("currentTime") ZonedDateTime currentTime); 

}
