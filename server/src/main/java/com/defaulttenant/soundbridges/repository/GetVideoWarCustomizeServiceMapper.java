package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F1B8FD6090B839880D387515F2A67452; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetVideoWarCustomizeServiceMapper {

List<AnonymousStructure_F1B8FD6090B839880D387515F2A67452> getAnonymousStructure_F1B8FD6090B839880D387515F2A67452(@Param("userId") String userId); 

}
