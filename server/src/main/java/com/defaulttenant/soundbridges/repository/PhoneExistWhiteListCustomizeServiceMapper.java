package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A1E92C449C57993FACCA57703D1D6FDC; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface PhoneExistWhiteListCustomizeServiceMapper {

List<AnonymousStructure_A1E92C449C57993FACCA57703D1D6FDC> getAnonymousStructure_A1E92C449C57993FACCA57703D1D6FDC(@Param("phone") String phone, @Param("id") Long id); 

List<AnonymousStructure_A1E92C449C57993FACCA57703D1D6FDC> getAnonymousStructure_A1E92C449C57993FACCA57703D1D6FDC1(@Param("phone") String phone); 

}
