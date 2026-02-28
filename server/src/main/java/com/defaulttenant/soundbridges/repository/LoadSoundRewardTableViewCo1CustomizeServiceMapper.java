package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E92A14D0F246450D62B05758F4982B75; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadSoundRewardTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_E92A14D0F246450D62B05758F4982B75> getAnonymousStructure_E92A14D0F246450D62B05758F4982B75(@Param("filter") SoundRewardEntity filter, @Param("EndTime") ZonedDateTime EndTime, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("StartTime") ZonedDateTime StartTime, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_E92A14D0F246450D62B05758F4982B75(@Param("filter") SoundRewardEntity filter, @Param("EndTime") ZonedDateTime EndTime, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("StartTime") ZonedDateTime StartTime, @Param("sort") String sort, @Param("order") String order); 

}
