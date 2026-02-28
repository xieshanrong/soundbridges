package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E6F8194367DD26A5E795A7144D117BE2; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetUserOverriddenLcap_authCustomizeServiceMapper {

List<AnonymousStructure_E6F8194367DD26A5E795A7144D117BE2> getAnonymousStructure_E6F8194367DD26A5E795A7144D117BE2(@Param("userId") String userId); 

}
