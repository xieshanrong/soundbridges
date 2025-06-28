package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B5031BE337A8E75F153A8EDD97EDE05B; 
import org.apache.ibatis.annotations.Param; 

public interface GetLoginInfoRoleCustomizeServiceMapper {

List<AnonymousStructure_B5031BE337A8E75F153A8EDD97EDE05B> getAnonymousStructure_B5031BE337A8E75F153A8EDD97EDE05B(@Param("userId") String userId); 

}
