package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0695500381F1AB551742491037C6E904; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetEntityMetaByNameCustomizeServiceMapper {

List<AnonymousStructure_0695500381F1AB551742491037C6E904> getAnonymousStructure_0695500381F1AB551742491037C6E904(@Param("name") String name); 

}
