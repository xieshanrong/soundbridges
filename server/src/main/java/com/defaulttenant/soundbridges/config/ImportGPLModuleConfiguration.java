package com.defaulttenant.soundbridges.config; 

import org.springframework.context.annotation.Import; 
import org.springframework.context.annotation.Configuration; 
import callRelated.api.ImageToVideo; 
import com.baogu.login.guardiantreasurelogin.api.checkTokenApi; 
import com.hyzs.wss.WssConnect; 
import com.example.lcbIpUtil.api.LoginInfoUtil; 

@Configuration
@Import(value = { WssConnect.class,LoginInfoUtil.class,ImageToVideo.class,checkTokenApi.class})
public class ImportGPLModuleConfiguration {

}
