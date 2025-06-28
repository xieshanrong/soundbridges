package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F596B746DC08704D55A3AF5333D966BF; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPJudgeSaveEntityOrLogicMetaCustomizeServiceMapper {

List<AnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC> getAnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC(@Param("saveEntityOrLogicNameList") List<String> saveEntityOrLogicNameList); 

List<AnonymousStructure_F596B746DC08704D55A3AF5333D966BF> getAnonymousStructure_F596B746DC08704D55A3AF5333D966BF(@Param("saveEntityOrLogicNameList") List<String> saveEntityOrLogicNameList); 

}
