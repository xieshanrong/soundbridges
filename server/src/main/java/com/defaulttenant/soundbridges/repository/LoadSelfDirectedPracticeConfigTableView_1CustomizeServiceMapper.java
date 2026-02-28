package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SelfDirectedPracticeConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B64BD634914AA4A9A5A1160167087986; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadSelfDirectedPracticeConfigTableView_1CustomizeServiceMapper {

List<AnonymousStructure_B64BD634914AA4A9A5A1160167087986> getAnonymousStructure_B64BD634914AA4A9A5A1160167087986(@Param("filter") SelfDirectedPracticeConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_B64BD634914AA4A9A5A1160167087986(@Param("filter") SelfDirectedPracticeConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
