package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SmsSendRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface ExportSmsSendRecordCustomizeServiceMapper {

List<AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6> getAnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6(@Param("filter") SmsSendRecordEntity filter, @Param("startTime") ZonedDateTime startTime, @Param("endTime") ZonedDateTime endTime); 

}
