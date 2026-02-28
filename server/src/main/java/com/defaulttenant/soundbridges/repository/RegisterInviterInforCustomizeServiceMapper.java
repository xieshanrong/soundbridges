package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9380A93654C063943CCD6F0C0A509392; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A56E092EBC374AFE9635524287B31CB3; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface RegisterInviterInforCustomizeServiceMapper {

List<AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B> getAnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B(@Param("inviterUserId") String inviterUserId, @Param("code") String code); 

List<AnonymousStructure_9380A93654C063943CCD6F0C0A509392> getAnonymousStructure_9380A93654C063943CCD6F0C0A509392(@Param("userId") String userId); 

List<AnonymousStructure_A56E092EBC374AFE9635524287B31CB3> getAnonymousStructure_A56E092EBC374AFE9635524287B31CB3(@Param("inviteePhone") String inviteePhone); 

List<AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3> getAnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3(@Param("inviteeUserIds") List<String> inviteeUserIds); 

List<AnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE> getAnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE(@Param("taskId") Long taskId); 

}
