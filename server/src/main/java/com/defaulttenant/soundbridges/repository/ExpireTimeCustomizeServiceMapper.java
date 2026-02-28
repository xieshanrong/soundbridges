package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C626CACBC58BA06887EEAAA70FAD3591; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface ExpireTimeCustomizeServiceMapper {

List<AnonymousStructure_C626CACBC58BA06887EEAAA70FAD3591> getAnonymousStructure_C626CACBC58BA06887EEAAA70FAD3591(@Param("nowTime") ZonedDateTime nowTime); 

}
