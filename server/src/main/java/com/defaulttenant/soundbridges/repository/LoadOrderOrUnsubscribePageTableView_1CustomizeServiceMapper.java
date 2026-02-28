package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.NewCallSubscriptionsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F3238B9725B99D9196B36BC500B51881; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadOrderOrUnsubscribePageTableView_1CustomizeServiceMapper {

List<AnonymousStructure_F3238B9725B99D9196B36BC500B51881> getAnonymousStructure_F3238B9725B99D9196B36BC500B51881(@Param("filter") NewCallSubscriptionsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_F3238B9725B99D9196B36BC500B51881(@Param("filter") NewCallSubscriptionsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
