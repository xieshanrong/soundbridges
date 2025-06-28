package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_47C167E7217746A55100F50A57F637C0; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_99BA20F3093BB3AC3F3CA0BCA6D65EB8; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPLoadAddRoleUserTableViewCustomizeServiceMapper {

List<AnonymousStructure_99BA20F3093BB3AC3F3CA0BCA6D65EB8> getAnonymousStructure_99BA20F3093BB3AC3F3CA0BCA6D65EB8(@Param("roleId") Long roleId); 

List<AnonymousStructure_47C167E7217746A55100F50A57F637C0> getAnonymousStructure_47C167E7217746A55100F50A57F637C0(@Param("userIds") List<String> userIds); 

}
