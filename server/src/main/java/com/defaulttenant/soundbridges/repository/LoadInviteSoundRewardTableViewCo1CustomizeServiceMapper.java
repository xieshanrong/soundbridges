package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.InviteSoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadInviteSoundRewardTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9> getAnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9(@Param("filter") InviteSoundRewardEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9(@Param("filter") InviteSoundRewardEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
