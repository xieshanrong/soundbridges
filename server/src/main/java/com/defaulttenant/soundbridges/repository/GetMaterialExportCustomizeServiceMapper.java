package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_40B933B91721EF3FF2A40365B06DB74E; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetMaterialExportCustomizeServiceMapper {

List<AnonymousStructure_40B933B91721EF3FF2A40365B06DB74E> getAnonymousStructure_40B933B91721EF3FF2A40365B06DB74E(@Param("categoty") MaterTypeEnum categoty); 

}
