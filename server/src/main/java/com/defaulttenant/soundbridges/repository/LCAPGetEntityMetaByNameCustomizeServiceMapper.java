package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetEntityMetaByNameCustomizeServiceMapper {

List<AnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC> getAnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC(@Param("name") String name); 

}
