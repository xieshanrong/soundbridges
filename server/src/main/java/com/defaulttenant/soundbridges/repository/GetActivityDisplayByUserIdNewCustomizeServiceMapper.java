package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_09225BA22E511F711273769FF96852D8; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_450EF74AA94BEA80E42E1BC965CA39A1; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D43D8CE920DD89DE4392C9C1EF2F8D84; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetActivityDisplayByUserIdNewCustomizeServiceMapper {

List<String> getSql1(@Param("userid") String userid); 

List<AnonymousStructure_09225BA22E511F711273769FF96852D8> getAnonymousStructure_09225BA22E511F711273769FF96852D8(@Param("activityId") Long activityId); 

List<AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991> getAnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991(@Param("item") SoundTaskConfigEntity item); 

List<AnonymousStructure_450EF74AA94BEA80E42E1BC965CA39A1> getSql2(@Param("id") Long id, @Param("userid") String userid); 

AnonymousStructure_D43D8CE920DD89DE4392C9C1EF2F8D84 getSql3(@Param("userid") String userid); 

List<String> getSql4(@Param("id") Long id, @Param("userid") String userid); 

List<String> getSql5(@Param("id") Long id, @Param("userid") String userid); 

List<AnonymousStructure_450EF74AA94BEA80E42E1BC965CA39A1> getSql6(@Param("id") Long id, @Param("userid") String userid); 

List<String> getSql7(@Param("id") Long id, @Param("userid") String userid); 

}
