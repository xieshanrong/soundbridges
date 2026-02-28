package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundActivityEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_09225BA22E511F711273769FF96852D8; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_450EF74AA94BEA80E42E1BC965CA39A1; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetActivityDisplayByUserIdCustomizeServiceMapper {

List<AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32> getAnonymousStructure_209C26CB6D7D2328C933E2D41C590C32(); 

List<AnonymousStructure_09225BA22E511F711273769FF96852D8> getAnonymousStructure_09225BA22E511F711273769FF96852D8(@Param("head") SoundActivityEntity head); 

List<String> getSql1(@Param("id") Long id, @Param("userid") String userid); 

List<AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991> getAnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991(@Param("item") SoundTaskConfigEntity item); 

List<AnonymousStructure_450EF74AA94BEA80E42E1BC965CA39A1> getSql2(@Param("id") Long id, @Param("userid") String userid); 

List<AnonymousStructure_450EF74AA94BEA80E42E1BC965CA39A1> getSql3(@Param("id") Long id, @Param("userid") String userid); 

}
