package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.InviterRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadInviterRecordTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3> getAnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3(@Param("filter") InviterRecordEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3(@Param("filter") InviterRecordEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
