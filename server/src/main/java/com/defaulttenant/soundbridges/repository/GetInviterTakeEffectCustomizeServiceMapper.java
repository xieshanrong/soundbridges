package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_257FED849F2308B2CC1303D0389F8F1B; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetInviterTakeEffectCustomizeServiceMapper {

List<AnonymousStructure_257FED849F2308B2CC1303D0389F8F1B> getAnonymousStructure_257FED849F2308B2CC1303D0389F8F1B(@Param("userId") String userId); 

List<AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3> getAnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3(); 

}
