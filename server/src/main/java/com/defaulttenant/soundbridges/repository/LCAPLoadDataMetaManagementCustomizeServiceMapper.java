package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F596B746DC08704D55A3AF5333D966BF; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPLoadDataMetaManagementCustomizeServiceMapper {

List<AnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC> getAnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC(@Param("search") String search); 

List<AnonymousStructure_F596B746DC08704D55A3AF5333D966BF> getAnonymousStructure_F596B746DC08704D55A3AF5333D966BF(@Param("search") String search); 

List<AnonymousStructure_F596B746DC08704D55A3AF5333D966BF> getAnonymousStructure_F596B746DC08704D55A3AF5333D966BF1(@Param("search") String search); 

}
