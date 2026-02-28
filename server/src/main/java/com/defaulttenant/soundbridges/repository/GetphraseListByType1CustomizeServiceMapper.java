package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.enumeration.PhraseTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B64BD634914AA4A9A5A1160167087986; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetphraseListByType1CustomizeServiceMapper {

List<AnonymousStructure_B64BD634914AA4A9A5A1160167087986> getAnonymousStructure_B64BD634914AA4A9A5A1160167087986(@Param("type") PhraseTypeEnum type); 

}
