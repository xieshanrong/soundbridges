package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1AECE38821558C97073F0EAF91CF3DF4; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface QueryNovelContentLengthCustomizeServiceMapper {

List<AnonymousStructure_1AECE38821558C97073F0EAF91CF3DF4> getAnonymousStructure_1AECE38821558C97073F0EAF91CF3DF4(@Param("novelId") Long novelId); 

}
