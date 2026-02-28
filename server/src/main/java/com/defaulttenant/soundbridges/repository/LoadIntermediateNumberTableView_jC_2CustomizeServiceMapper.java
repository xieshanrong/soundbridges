package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.CallRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadIntermediateNumberTableView_jC_2CustomizeServiceMapper {

List<AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735> getAnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735(@Param("filter") CallRecordsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735(@Param("filter") CallRecordsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
