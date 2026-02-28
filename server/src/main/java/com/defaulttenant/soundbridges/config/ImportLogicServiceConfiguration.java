package com.defaulttenant.soundbridges.config; 

import com.defaulttenant.soundbridges.javalogic.AesDecFrontService; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesDecryptByEcbService; 
import com.defaulttenant.soundbridges.javalogic.AesDecryptService; 
import com.defaulttenant.soundbridges.javalogic.AesEncFrontRervice; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.javalogic.AesEncryptByEcbService; 
import com.defaulttenant.soundbridges.javalogic.Base64SizeService; 
import com.defaulttenant.soundbridges.javalogic.CheckFilter; 
import com.defaulttenant.soundbridges.javalogic.CheckFilterConfig; 
import com.defaulttenant.soundbridges.javalogic.CompareToService; 
import com.defaulttenant.soundbridges.javalogic.ConversionTimeService; 
import com.defaulttenant.soundbridges.javalogic.ConvertJsonToXmlService; 
import com.defaulttenant.soundbridges.javalogic.DesensitizeNameService; 
import com.defaulttenant.soundbridges.javalogic.DowloadStrService; 
import com.defaulttenant.soundbridges.javalogic.EncodeAes5GService; 
import com.defaulttenant.soundbridges.javalogic.FilterHandleService; 
import com.defaulttenant.soundbridges.javalogic.GenerateSignService; 
import com.defaulttenant.soundbridges.javalogic.GenerateSmsSignService; 
import com.defaulttenant.soundbridges.javalogic.GenerateUniqueInviteCoService; 
import com.defaulttenant.soundbridges.javalogic.GetBase64StrService; 
import com.defaulttenant.soundbridges.javalogic.GetCloudIdService; 
import com.defaulttenant.soundbridges.javalogic.GetCsidService; 
import com.defaulttenant.soundbridges.javalogic.GetEncodeUrlService; 
import com.defaulttenant.soundbridges.javalogic.GetLastHourTimeRangeService; 
import com.defaulttenant.soundbridges.javalogic.GetSm3HashService; 
import com.defaulttenant.soundbridges.javalogic.GetTimeStampService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.GnerateCodeService; 
import com.defaulttenant.soundbridges.javalogic.Javalogic1Service; 
import com.defaulttenant.soundbridges.javalogic.JudgeStartService; 
import com.defaulttenant.soundbridges.javalogic.Md5HexService; 
import com.defaulttenant.soundbridges.javalogic.OrderSignService; 
import com.defaulttenant.soundbridges.javalogic.ParseHeaderService; 
import com.defaulttenant.soundbridges.javalogic.ParseWhilteHeaderService; 
import com.defaulttenant.soundbridges.javalogic.PlusMinutesService; 
import com.defaulttenant.soundbridges.javalogic.QrCodeSignService; 
import com.defaulttenant.soundbridges.javalogic.RecognitionAccuracyService; 
import com.defaulttenant.soundbridges.javalogic.RegTimeService; 
import com.defaulttenant.soundbridges.javalogic.SecondTimeService; 
import com.defaulttenant.soundbridges.javalogic.SecurityFilterConfig; 
import com.defaulttenant.soundbridges.javalogic.SendCardsService; 
import com.defaulttenant.soundbridges.javalogic.SendXmlPostService; 
import com.defaulttenant.soundbridges.javalogic.Sign5gService; 
import com.defaulttenant.soundbridges.javalogic.SignService; 
import com.defaulttenant.soundbridges.javalogic.Sm4decryptCBCService; 
import com.defaulttenant.soundbridges.javalogic.Sm4encryptCBCService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.javalogic.TimestampValidService; 
import com.defaulttenant.soundbridges.javalogic.ToMapService; 
import com.defaulttenant.soundbridges.javalogic.URLEncodeUtils; 
import com.defaulttenant.soundbridges.javalogic.UploadSecondService; 
import com.defaulttenant.soundbridges.javalogic.UrlBase64Service; 
import com.defaulttenant.soundbridges.javalogic.UrlDecodeDemoService; 
import com.defaulttenant.soundbridges.javalogic.UserEnrollmentService; 
import com.defaulttenant.soundbridges.javalogic.VerifyDigestService; 
import com.defaulttenant.soundbridges.javalogic.VerifySignService; 
import com.defaulttenant.soundbridges.javalogic.VerifySm2Service; 
import com.defaulttenant.soundbridges.javalogic.WechatCreateSignature; 
import com.defaulttenant.soundbridges.javalogic.WechatGetAccessToken; 
import com.defaulttenant.soundbridges.javalogic.WechatGetJsapiTicket; 
import com.defaulttenant.soundbridges.javalogic.WechatGetPhoneNumber; 
import org.springframework.context.annotation.Configuration; 
import org.springframework.context.annotation.Import; 

@Configuration
@Import(value = { WechatCreateSignature.class,RecognitionAccuracyService.class,ToMapService.class,TimestampValidService.class,VerifySm2Service.class,Md5HexService.class,Sm4decryptCBCService.class,WechatGetJsapiTicket.class,Sm4encryptCBCService.class,GnerateCodeService.class,TimestampService.class,CompareToService.class,DesensitizeNameService.class,GenerateUniqueInviteCoService.class,UploadSecondService.class,DowloadStrService.class,JudgeStartService.class,SecondTimeService.class,UrlDecodeDemoService.class,GetBase64StrService.class,AesDecryptByEcbService.class,AesEncryptByEcbService.class,FilterHandleService.class,OrderSignService.class,SecurityFilterConfig.class,CheckFilterConfig.class,SignService.class,RegTimeService.class,GetCloudIdService.class,GenerateSignService.class,EncodeAes5GService.class,SendCardsService.class,WechatGetPhoneNumber.class,PlusMinutesService.class,UserEnrollmentService.class,ParseWhilteHeaderService.class,QrCodeSignService.class,ParseHeaderService.class,ConversionTimeService.class,ConvertJsonToXmlService.class,WechatGetAccessToken.class,AesDecService.class,VerifyDigestService.class,SendXmlPostService.class,GenerateSmsSignService.class,GetSm3HashService.class,AesEncFrontRervice.class,URLEncodeUtils.class,AesDecFrontService.class,GetEncodeUrlService.class,GetCsidService.class,GetTimeStampService.class,Sign5gService.class,GetTraIdService.class,AesEncService.class,UrlBase64Service.class,Javalogic1Service.class,CheckFilter.class,VerifySignService.class,GetLastHourTimeRangeService.class,AesDecryptService.class,Base64SizeService.class})
public class ImportLogicServiceConfiguration {

}
