package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SysDictItemEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_482F97A943F24B2926689AD6BE14797A; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface SysDictItemCreateUpdateCustomizeServiceMapper {

List<AnonymousStructure_482F97A943F24B2926689AD6BE14797A> getAnonymousStructure_482F97A943F24B2926689AD6BE14797A(@Param("sysDictItem") SysDictItemEntity sysDictItem); 

List<AnonymousStructure_482F97A943F24B2926689AD6BE14797A> getAnonymousStructure_482F97A943F24B2926689AD6BE14797A1(@Param("sysDictItem") SysDictItemEntity sysDictItem); 

}
