package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.BannerConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5297D3E0DEB09EB344F264F952300A85; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadBannerConfigTableViewCo2CustomizeServiceMapper {

List<AnonymousStructure_5297D3E0DEB09EB344F264F952300A85> getAnonymousStructure_5297D3E0DEB09EB344F264F952300A85(@Param("filter") BannerConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_5297D3E0DEB09EB344F264F952300A85(@Param("filter") BannerConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
