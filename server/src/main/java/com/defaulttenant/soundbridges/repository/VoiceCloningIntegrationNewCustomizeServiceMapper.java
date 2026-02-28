package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface VoiceCloningIntegrationNewCustomizeServiceMapper {

List<AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65> getAnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65(@Param("phone") String phone); 

List<AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306> getAnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306(@Param("phone") String phone); 

}
