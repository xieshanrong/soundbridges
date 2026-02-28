package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C626CACBC58BA06887EEAAA70FAD3591; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetExpireTimeByUseridCustomizeServiceMapper {

List<AnonymousStructure_C626CACBC58BA06887EEAAA70FAD3591> getAnonymousStructure_C626CACBC58BA06887EEAAA70FAD3591(@Param("userId") String userId); 

}
