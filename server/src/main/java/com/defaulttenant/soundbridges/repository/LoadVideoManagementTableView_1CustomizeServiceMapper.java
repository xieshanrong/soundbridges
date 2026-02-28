package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.VideoParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadVideoManagementTableView_1CustomizeServiceMapper {

List<AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508> getAnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508(@Param("filter") VideoParamStructure filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508(@Param("filter") VideoParamStructure filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
