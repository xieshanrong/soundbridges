package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.InviterRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.entities.SoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1CF90B5292ECACBD3E211125270CB111; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_77756B24823D9EAB5A138D7A5E63F973; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface SetSoundRewardCustomizeServiceMapper {

LCAPUser getSql1(@Param("userId") String userId); 

List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(@Param("materialConfigId") String materialConfigId, @Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") com.netease.lowcode.auth.domain.LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("taskId") Long taskId); 

List<AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE> getAnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") com.netease.lowcode.auth.domain.LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("categoryId") Long categoryId); 

SoundRewardEntity getSql2(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") com.netease.lowcode.auth.domain.LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("materialConfigId") String materialConfigId, @Param("taskId") Long taskId); 

List<AnonymousStructure_1CF90B5292ECACBD3E211125270CB111> getAnonymousStructure_1CF90B5292ECACBD3E211125270CB111(@Param("LCAPUser") LCAPUser LCAPUser, @Param("materialConfigId") String materialConfigId, @Param("taskId") Long taskId); 

List<AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3> getAnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3(@Param("userId") String userId); 

List<AnonymousStructure_77756B24823D9EAB5A138D7A5E63F973> getAnonymousStructure_77756B24823D9EAB5A138D7A5E63F973(@Param("InviterRecord") InviterRecordEntity InviterRecord); 

Long getSql3(@Param("InviterRecord") InviterRecordEntity InviterRecord); 

}
