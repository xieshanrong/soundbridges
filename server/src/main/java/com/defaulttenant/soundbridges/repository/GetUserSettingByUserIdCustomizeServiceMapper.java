package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DF64EF539A6400DA163217458C100098; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetUserSettingByUserIdCustomizeServiceMapper {

List<AnonymousStructure_DF64EF539A6400DA163217458C100098> getAnonymousStructure_DF64EF539A6400DA163217458C100098(@Param("userId") String userId); 

}
