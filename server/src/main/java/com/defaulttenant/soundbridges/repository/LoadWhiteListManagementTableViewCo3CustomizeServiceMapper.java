package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.WhiteListFilterStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_561448624BFD232B06AC08323D0C5E2B; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadWhiteListManagementTableViewCo3CustomizeServiceMapper {

List<AnonymousStructure_561448624BFD232B06AC08323D0C5E2B> getAnonymousStructure_561448624BFD232B06AC08323D0C5E2B(@Param("filter") WhiteListFilterStructure filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_561448624BFD232B06AC08323D0C5E2B(@Param("filter") WhiteListFilterStructure filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
