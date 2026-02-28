package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface RegisterInviterInfor1CustomizeServiceMapper {

List<AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B> getAnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B(@Param("inviterUserId") String inviterUserId, @Param("code") String code); 

List<AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3> getAnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3(@Param("userId") String userId); 

List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(@Param("userId") String userId); 

List<AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED> getAnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED(@Param("LCAPUser") AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C LCAPUser); 

List<AnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE> getAnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE(@Param("taskId") Long taskId); 

}
