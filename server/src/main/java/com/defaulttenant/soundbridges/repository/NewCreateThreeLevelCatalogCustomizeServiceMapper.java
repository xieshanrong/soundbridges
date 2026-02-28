package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8D570B91F379C315936BA649AD1B5688; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_ADFBD7CA6DD37AFBBA96AC1A5DCC0D42; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface NewCreateThreeLevelCatalogCustomizeServiceMapper {

List<AnonymousStructure_8D570B91F379C315936BA649AD1B5688> getAnonymousStructure_8D570B91F379C315936BA649AD1B5688(@Param("userId") String userId); 

List<AnonymousStructure_ADFBD7CA6DD37AFBBA96AC1A5DCC0D42> getAnonymousStructure_ADFBD7CA6DD37AFBBA96AC1A5DCC0D42(@Param("userId") String userId); 

}
