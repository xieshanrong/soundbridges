package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_082A64F28BC61D854731F95061D80EE0; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetVBCardSettingInfoByPhone1CustomizeServiceMapper {

List<AnonymousStructure_082A64F28BC61D854731F95061D80EE0> getAnonymousStructure_082A64F28BC61D854731F95061D80EE0(@Param("phone") String phone); 

}
