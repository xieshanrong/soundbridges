package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2501131139DA0F79DE8470C5A4DB3D3B; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface CreateQuickCateConNameCustomizeServiceMapper {

List<AnonymousStructure_2501131139DA0F79DE8470C5A4DB3D3B> getAnonymousStructure_2501131139DA0F79DE8470C5A4DB3D3B(@Param("userid") String userid, @Param("cId") Long cId); 

List<AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF> getAnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF(@Param("cId") Long cId); 

}
