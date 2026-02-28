package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0481B806CBDD1EED1F21958553624279; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetCateNumList1CustomizeServiceMapper {

List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719(@Param("category") MaterTypeEnum category, @Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D7191(@Param("category") MaterTypeEnum category); 

List<AnonymousStructure_0481B806CBDD1EED1F21958553624279> getAnonymousStructure_0481B806CBDD1EED1F21958553624279(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D7192(); 

}
