package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SysDictItemEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_482F97A943F24B2926689AD6BE14797A; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadSysDictConfigTableViewCo2CustomizeServiceMapper {

List<AnonymousStructure_482F97A943F24B2926689AD6BE14797A> getAnonymousStructure_482F97A943F24B2926689AD6BE14797A(@Param("filter") SysDictItemEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_482F97A943F24B2926689AD6BE14797A(@Param("filter") SysDictItemEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
