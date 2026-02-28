package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E5994FA37CC5E886496A953F474F4C81; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPBatchUpdateDeptUserCustomizeServiceMapper {

List<AnonymousStructure_E5994FA37CC5E886496A953F474F4C81> getAnonymousStructure_E5994FA37CC5E886496A953F474F4C81(@Param("oldDeptId") String oldDeptId, @Param("userIds") List<String> userIds); 

List<AnonymousStructure_E5994FA37CC5E886496A953F474F4C81> getAnonymousStructure_E5994FA37CC5E886496A953F474F4C811(@Param("userIdList") List<String> userIdList, @Param("deptId") String deptId); 

}
