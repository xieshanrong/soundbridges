package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface AddListQuickContentCustomizeServiceMapper {

List<AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A> getAnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A(@Param("groupparam") String groupparam); 

}
