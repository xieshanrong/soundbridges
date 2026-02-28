package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.BlessingRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadBlessingRecordsPageTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8> getAnonymousStructure_9D129BD40911AE823B57E63CC466FAD8(@Param("filter") BlessingRecordsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_9D129BD40911AE823B57E63CC466FAD8(@Param("filter") BlessingRecordsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
