package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7DBFAFA163BF982885CE167662EB218; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetUserModal1CustomizeServiceMapper {

List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(@Param("currentUserId") String currentUserId); 

List<AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6> getAnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6(); 

}
