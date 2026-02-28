package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.FileUploadRecordVoStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetFileUploadUrlCustomizeServiceMapper {

List<AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306> getAnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306(@Param("vo") FileUploadRecordVoStructure vo); 

List<FileUploadRecordEntity> getSql1(@Param("vo") FileUploadRecordVoStructure vo); 

}
