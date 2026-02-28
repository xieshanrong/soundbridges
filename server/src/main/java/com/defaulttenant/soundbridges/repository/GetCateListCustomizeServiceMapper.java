package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetCateListCustomizeServiceMapper {

List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719(@Param("category") MaterTypeEnum category, @Param("userId") String userId); 

List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D7191(@Param("category") MaterTypeEnum category); 

List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D7192(); 

}
