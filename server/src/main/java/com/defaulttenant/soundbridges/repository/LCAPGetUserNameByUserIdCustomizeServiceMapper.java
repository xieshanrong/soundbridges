package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_47C167E7217746A55100F50A57F637C0; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetUserNameByUserIdCustomizeServiceMapper {

List<AnonymousStructure_47C167E7217746A55100F50A57F637C0> getAnonymousStructure_47C167E7217746A55100F50A57F637C0(@Param("userId") String userId); 

}
