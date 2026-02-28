package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D3C141F14DDB285E013F326A05141913; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPLoadAddRoleUserTableViewCustomizeServiceMapper {

List<AnonymousStructure_D3C141F14DDB285E013F326A05141913> getAnonymousStructure_D3C141F14DDB285E013F326A05141913(@Param("roleId") Long roleId); 

List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(@Param("userIds") List<String> userIds); 

}
