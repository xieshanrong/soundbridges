package com.defaulttenant.soundbridges.config; 

import callRelated.api.ImageToVideo; 
import callRelated.controller.MessageApi; 
import com.baogu.login.guardiantreasurelogin.api.checkTokenApi; 
import com.cmnet.component.redis.tool.api.DistributedLockUtil; 
import com.cola.backendTracking.api.LogApi; 
import com.cola.cloudDisk.api.CloudDiskApi; 
import com.cola.custSpeechTranscription.api.CustConApi; 
import com.cola.custSpeechTranscription.cust.CustChatConApi; 
import com.cola.standardLog.api.LogService; 
import com.example.demo.cust.ChatConApi; 
import com.example.lcbIpUtil.api.LoginInfoUtil; 
import com.hyzs.wss.WssConnect; 
import com.netease.lowcode.security.logic.SecurityLogic; 
import com.pernode.verify.api.Controller.VerifyController; 
import org.springframework.context.annotation.Configuration; 
import org.springframework.context.annotation.Import; 

@Configuration
@Import(value = { CustConApi.class,LogApi.class,ChatConApi.class,LoginInfoUtil.class,LogService.class,CustChatConApi.class,checkTokenApi.class,DistributedLockUtil.class,CloudDiskApi.class,WssConnect.class,ImageToVideo.class,MessageApi.class,SecurityLogic.class,VerifyController.class})
public class ImportGPLModuleConfiguration {

}
