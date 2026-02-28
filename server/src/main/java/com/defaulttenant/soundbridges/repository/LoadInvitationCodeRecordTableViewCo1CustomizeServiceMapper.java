package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.InvitationCodeRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadInvitationCodeRecordTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B> getAnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B(@Param("filter") InvitationCodeRecordEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B(@Param("filter") InvitationCodeRecordEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
