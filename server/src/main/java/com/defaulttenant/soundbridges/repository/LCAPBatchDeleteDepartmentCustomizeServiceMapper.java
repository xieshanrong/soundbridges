package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C3F54AE7C6EB0826B17CF78EDFE6659E; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E5994FA37CC5E886496A953F474F4C81; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPBatchDeleteDepartmentCustomizeServiceMapper {

List<String> getString(@Param("ids") List<Long> ids); 

List<AnonymousStructure_E5994FA37CC5E886496A953F474F4C81> getAnonymousStructure_E5994FA37CC5E886496A953F474F4C81(@Param("deptIdList") List<String> deptIdList); 

List<AnonymousStructure_C3F54AE7C6EB0826B17CF78EDFE6659E> getSql1(@Param("deptIdList") List<String> deptIdList); 

}
