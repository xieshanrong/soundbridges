package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetDeptIdByUserIdCustomizeServiceMapper {

List<AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844> getAnonymousStructure_A4435D91E046C17D35D7B07D19FAA844(@Param("userId") String userId); 

}
