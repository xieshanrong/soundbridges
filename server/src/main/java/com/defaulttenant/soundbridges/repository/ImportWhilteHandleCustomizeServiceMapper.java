package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentWhitelistEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CACD5355A1D182591C8B4B78879C230; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface ImportWhilteHandleCustomizeServiceMapper {

List<AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956> getAnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956(@Param("item") UserEnrollmentWhitelistEntity item); 

List<AnonymousStructure_6CACD5355A1D182591C8B4B78879C230> getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(@Param("phList") List<String> phList); 

}
