package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.ActivityResourceAllocationEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadActivityResourceAllocationTableViewCo4CustomizeServiceMapper {

List<AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3> getAnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3(@Param("filter") ActivityResourceAllocationEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3(@Param("filter") ActivityResourceAllocationEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
