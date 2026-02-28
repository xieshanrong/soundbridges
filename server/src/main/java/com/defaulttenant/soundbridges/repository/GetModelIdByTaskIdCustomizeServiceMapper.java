package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6951ABF9297B16DD39569792BBDC5721; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetModelIdByTaskIdCustomizeServiceMapper {

List<AnonymousStructure_6951ABF9297B16DD39569792BBDC5721> getAnonymousStructure_6951ABF9297B16DD39569792BBDC5721(@Param("taskId") String taskId); 

}
