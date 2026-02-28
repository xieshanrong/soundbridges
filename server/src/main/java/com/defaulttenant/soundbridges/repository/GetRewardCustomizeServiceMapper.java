package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_BD40A8E6775E5E2A74F645051A097125; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DF735ACFE8797BE9BAA6E4CA999099D8; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetRewardCustomizeServiceMapper {

List<AnonymousStructure_DF735ACFE8797BE9BAA6E4CA999099D8> getSql1(@Param("userid") String userid); 

List<AnonymousStructure_BD40A8E6775E5E2A74F645051A097125> getSql2(@Param("userid") String userid); 

}
