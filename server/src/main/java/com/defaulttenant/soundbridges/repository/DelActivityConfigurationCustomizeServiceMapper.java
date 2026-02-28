package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_09225BA22E511F711273769FF96852D8; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface DelActivityConfigurationCustomizeServiceMapper {

List<AnonymousStructure_09225BA22E511F711273769FF96852D8> getAnonymousStructure_09225BA22E511F711273769FF96852D8(@Param("activityId") Long activityId); 

List<AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991> getAnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991(@Param("taskIdList") List<Long> taskIdList); 

}
