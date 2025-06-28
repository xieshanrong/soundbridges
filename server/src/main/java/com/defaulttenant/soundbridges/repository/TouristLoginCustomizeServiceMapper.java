package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DB888B8BD7DBFF31665BCA5E50FB8625; 
import org.apache.ibatis.annotations.Param; 

public interface TouristLoginCustomizeServiceMapper {

List<AnonymousStructure_DB888B8BD7DBFF31665BCA5E50FB8625> getAnonymousStructure_DB888B8BD7DBFF31665BCA5E50FB8625(@Param("tourist") LCAPUser tourist); 

}
