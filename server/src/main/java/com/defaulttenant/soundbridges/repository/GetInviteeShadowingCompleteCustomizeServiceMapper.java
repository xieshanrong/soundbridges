package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.GetInviteeShadowingCompleteDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_55EC0DD15733B10FBBC540DC36B44C21; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_59EC12BC2252C231E768B533AE72CDF6; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetInviteeShadowingCompleteCustomizeServiceMapper {

List<AnonymousStructure_55EC0DD15733B10FBBC540DC36B44C21> getAnonymousStructure_55EC0DD15733B10FBBC540DC36B44C21(@Param("userId") String userId); 

List<AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9> getAnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9(@Param("idList") List<Long> idList, @Param("taskId") Long taskId); 

List<AnonymousStructure_59EC12BC2252C231E768B533AE72CDF6> getSql1(@Param("GetInviteeShadowingCompleteData") GetInviteeShadowingCompleteDataStructure GetInviteeShadowingCompleteData); 

}
