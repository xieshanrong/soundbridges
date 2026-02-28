package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4A48208A4596984A2D3A7247CE86F409; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DDEDAADFD591D622D6CA9AFAA9429F8C; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface FetchTrainingDataCustomizeServiceMapper {

List<AnonymousStructure_DDEDAADFD591D622D6CA9AFAA9429F8C> getSql1(); 

List<AnonymousStructure_4A48208A4596984A2D3A7247CE86F409> getSql2(@Param("item") String item); 

}
