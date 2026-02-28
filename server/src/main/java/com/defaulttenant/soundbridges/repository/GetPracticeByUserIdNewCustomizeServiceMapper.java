package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_BC42584C072ACDD433CD8CC4DEAA285D; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetPracticeByUserIdNewCustomizeServiceMapper {

List<AnonymousStructure_BC42584C072ACDD433CD8CC4DEAA285D> getSql1(@Param("userid") String userid); 

}
