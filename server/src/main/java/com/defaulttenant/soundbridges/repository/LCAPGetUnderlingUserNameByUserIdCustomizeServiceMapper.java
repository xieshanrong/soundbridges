package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetUnderlingUserNameByUserIdCustomizeServiceMapper {

List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

}
