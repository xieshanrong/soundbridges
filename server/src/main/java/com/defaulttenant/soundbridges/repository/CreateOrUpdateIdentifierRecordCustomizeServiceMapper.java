package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface CreateOrUpdateIdentifierRecordCustomizeServiceMapper {

List<AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5> getAnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5(@Param("req") NewCallReqStructure req); 

List<AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5> getAnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD51(@Param("req") NewCallReqStructure req); 

}
