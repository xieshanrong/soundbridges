package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E96EECB10B514D150294F34FC129101C; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface DeleteTempTokenCustomizeServiceMapper {

List<AnonymousStructure_E96EECB10B514D150294F34FC129101C> getAnonymousStructure_E96EECB10B514D150294F34FC129101C(@Param("expTime") ZonedDateTime expTime); 

}
