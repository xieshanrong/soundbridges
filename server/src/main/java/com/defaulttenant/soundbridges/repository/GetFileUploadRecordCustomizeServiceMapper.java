package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.FileUploadRecordVoStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_97EC8E2B34A721F62683685986E031A3; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetFileUploadRecordCustomizeServiceMapper {

List<AnonymousStructure_97EC8E2B34A721F62683685986E031A3> getSql1(@Param("vo") FileUploadRecordVoStructure vo); 

}
