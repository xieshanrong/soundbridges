package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.enumeration.PhraseTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_39B12C31946D152C84359EF9FC05624D; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetphraseListByType2CustomizeServiceMapper {

List<AnonymousStructure_39B12C31946D152C84359EF9FC05624D> getAnonymousStructure_39B12C31946D152C84359EF9FC05624D(@Param("type") PhraseTypeEnum type); 

}
