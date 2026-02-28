package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.FaceParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadSessionContentManageTableView_1CustomizeServiceMapper {

List<AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C> getAnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C(@Param("filter") FaceParamStructure filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C(@Param("filter") FaceParamStructure filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
