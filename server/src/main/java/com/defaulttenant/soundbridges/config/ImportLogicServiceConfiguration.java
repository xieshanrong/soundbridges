package com.defaulttenant.soundbridges.config; 

import org.springframework.context.annotation.Import; 
import org.springframework.context.annotation.Configuration; 
import com.defaulttenant.soundbridges.javalogic.SignService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 

@Configuration
@Import(value = { SignService.class,AesDecService.class,TimestampService.class,GetTraIdService.class,AesEncService.class})
public class ImportLogicServiceConfiguration {

}
