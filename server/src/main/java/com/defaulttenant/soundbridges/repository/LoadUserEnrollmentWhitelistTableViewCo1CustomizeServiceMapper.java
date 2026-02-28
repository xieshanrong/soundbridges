package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentWhitelistEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadUserEnrollmentWhitelistTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956> getAnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956(@Param("filter") UserEnrollmentWhitelistEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956(@Param("filter") UserEnrollmentWhitelistEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
