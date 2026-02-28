package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A05606C20DDFEAC8C617622F254DFA27; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface TouristLoginCustomizeServiceMapper {

List<AnonymousStructure_A05606C20DDFEAC8C617622F254DFA27> getAnonymousStructure_A05606C20DDFEAC8C617622F254DFA27(@Param("tourist") LCAPUser tourist); 

}
