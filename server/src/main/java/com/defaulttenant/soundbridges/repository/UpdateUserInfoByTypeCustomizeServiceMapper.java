package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6583170340A046BBFD1A6CB324D847F6; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface UpdateUserInfoByTypeCustomizeServiceMapper {

List<AnonymousStructure_6583170340A046BBFD1A6CB324D847F6> getAnonymousStructure_6583170340A046BBFD1A6CB324D847F6(@Param("type") String type); 

List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(@Param("userId") String userId); 

}
