package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_50BD4ABEFC50B2E9F29E486DDB8C03D5; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetCateContent_ytCustomizeServiceMapper {

List<AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF> getAnonymousStructure_C28EA652552D149CCF9D0156E3E130EF(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

List<AnonymousStructure_50BD4ABEFC50B2E9F29E486DDB8C03D5> getSql1(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("readingMaterialCategoryIdList") List<Long> readingMaterialCategoryIdList); 

List<AnonymousStructure_50BD4ABEFC50B2E9F29E486DDB8C03D5> getSql2(@Param("userId") String userId, @Param("categoryId") Long categoryId); 

}
