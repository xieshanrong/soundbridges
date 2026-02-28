package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetMaterialCategoryCustomizeServiceMapper {

List<AnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5> getAnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5(@Param("type") MaterTypeEnum type); 

}
