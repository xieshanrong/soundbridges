package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7DBFAFA163BF982885CE167662EB218; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface DelModelAndUpdateCollectionProcessCustomizeServiceMapper {

List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(@Param("userid") String userid, @Param("taskid") String taskid); 

}
