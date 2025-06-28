package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.NewCallSubscriptionsEntity; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413; 
import org.apache.ibatis.annotations.Param; 

public interface LoadOrderOrUnsubscribePageTableView_1CustomizeServiceMapper {

List<AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413> getAnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413(@Param("filter") NewCallSubscriptionsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413(@Param("filter") NewCallSubscriptionsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
