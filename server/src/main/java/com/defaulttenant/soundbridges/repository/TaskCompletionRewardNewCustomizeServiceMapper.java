package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.InviteSoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_67835270F457EE7C5D91A9E0E05035B7; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface TaskCompletionRewardNewCustomizeServiceMapper {

InviteSoundRewardEntity getSql1(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("materialConfigId") String materialConfigId, @Param("isrId") String isrId, @Param("taskId") Long taskId); 

List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(@Param("userId") String userId); 

List<AnonymousStructure_67835270F457EE7C5D91A9E0E05035B7> getAnonymousStructure_67835270F457EE7C5D91A9E0E05035B7(@Param("LCAPUser") com.defaulttenant.soundbridges.domain.entities.LCAPUser LCAPUser); 

}
