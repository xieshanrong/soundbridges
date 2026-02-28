package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.FeedBackEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_91DDAE98405A8AC0139A689F9958421E; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadFeedBackPageTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_91DDAE98405A8AC0139A689F9958421E> getAnonymousStructure_91DDAE98405A8AC0139A689F9958421E(@Param("filter") FeedBackEntity filter, @Param("sort") String sort, @Param("order") String order); 

}
