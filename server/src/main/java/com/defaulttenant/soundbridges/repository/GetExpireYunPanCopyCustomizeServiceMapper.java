package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetExpireYunPanCopyCustomizeServiceMapper {

List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(@Param("ph") String ph); 

List<AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A> getAnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A(@Param("userId") String userId); 

}
