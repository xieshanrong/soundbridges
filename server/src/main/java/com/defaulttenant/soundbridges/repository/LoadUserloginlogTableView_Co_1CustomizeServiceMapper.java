package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundBridgesLoginlogEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadUserloginlogTableView_Co_1CustomizeServiceMapper {

List<AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E> getAnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E(@Param("filter") SoundBridgesLoginlogEntity filter, @Param("statime") ZonedDateTime statime, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("endtime") ZonedDateTime endtime, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E(@Param("filter") SoundBridgesLoginlogEntity filter, @Param("statime") ZonedDateTime statime, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("endtime") ZonedDateTime endtime, @Param("sort") String sort, @Param("order") String order); 

List<AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E> getAnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E1(@Param("filter") SoundBridgesLoginlogEntity filter, @Param("statime") ZonedDateTime statime, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("endtime") ZonedDateTime endtime, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E1(@Param("filter") SoundBridgesLoginlogEntity filter, @Param("statime") ZonedDateTime statime, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("endtime") ZonedDateTime endtime, @Param("sort") String sort, @Param("order") String order); 

}
