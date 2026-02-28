package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4990AA6D71E6B543C57878365FCFC914; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_84AC4323CB8FF686BCCB68515097CD41; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface ReviewInteractionsCustomizeServiceMapper {

List<AnonymousStructure_4990AA6D71E6B543C57878365FCFC914> getAnonymousStructure_4990AA6D71E6B543C57878365FCFC914(@Param("intId") Long intId, @Param("userid") String userid); 

List<AnonymousStructure_84AC4323CB8FF686BCCB68515097CD41> getAnonymousStructure_84AC4323CB8FF686BCCB68515097CD41(@Param("intId") Long intId, @Param("userid") String userid); 

}
