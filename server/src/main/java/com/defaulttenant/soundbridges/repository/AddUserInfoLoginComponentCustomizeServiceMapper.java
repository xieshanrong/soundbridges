package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_97AD88138B346F766D8A34C39230ABB3; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E6F8194367DD26A5E795A7144D117BE2; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface AddUserInfoLoginComponentCustomizeServiceMapper {

List<AnonymousStructure_E6F8194367DD26A5E795A7144D117BE2> getAnonymousStructure_E6F8194367DD26A5E795A7144D117BE2(@Param("resutUserInfo") LCAPUser resutUserInfo); 

List<AnonymousStructure_E6F8194367DD26A5E795A7144D117BE2> getAnonymousStructure_E6F8194367DD26A5E795A7144D117BE21(@Param("resutUserInfo") LCAPUser resutUserInfo); 

List<AnonymousStructure_97AD88138B346F766D8A34C39230ABB3> getAnonymousStructure_97AD88138B346F766D8A34C39230ABB3(@Param("code") String code); 

}
