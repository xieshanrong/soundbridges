package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.Charset;
import java.util.Map;
//TODO：可在此处引入通用的工具类

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class WechatGetJsapiTicket {
    /**
    * 入口方法编写说明：入口方法是当低代码逻辑调用扩展逻辑时，会被调用的Java方法
    * 1、需要和扩展逻辑名称保持一致，入参名称、数据类型、顺序，返回值类型和左侧树节点定义的参数保持一致；
    * 2、不支持static方法。
    *
    * NASL类型和Java类型匹配关系：
    * NASL：Boolean， Java：java.lang.Boolean
    * NASL：Integer， Java：java.lang.Long
    * NASL：String，      Java：java.lang.String
    * NASL：Time，        Java：java.time.LocalTime
    * NASL：Date，        Java：java.time.LocalDate
    * NASL：DateTime，    Java：java.time.ZonedDateTime
    * NASL：Decimal， Java：java.math.BigDecimal
    * NASL：List，        Java：java.util.List
    * NASL：Map，     Java：java.util.Map
    *
    */
    private static final Logger log = LoggerFactory.getLogger("LCAP_EXTENSION_LOGGER");
    // private static final Logger log = LoggerFactory.getLogger(WechatGetJsapiTicket.class);

    private static String ticket;

    public String wechatGetJsapiTicket(String accessToken) {
        //TODO：此处可编写自定义Java代码
        try {
            RestTemplate restTemplate = new RestTemplate();
//            Map<String, String> requestParamMap = new HashMap<>();
//            requestParamMap.put("appid", miniProgramAppId);
//            requestParamMap.put("secret", miniProgramAppSecret);
            restTemplate.getMessageConverters().add(0, new StringHttpMessageConverter(Charset.forName("UTF-8")));
//            restTemplate.getMessageConverters().add(new ExtendMappingJackson2HttpMessageConverter());


            log.info("微信 --看看换回来的 Mapdto2 accessToken: {}",accessToken);

            String url = String.format( "https://api.weixin.qq.com/cgi-bin/ticket/getticket?access_token=%s&type=jsapi", accessToken);

            log.info("微信 --看看换回来的 Mapdto2 url: {}",url);
            Map dto  = restTemplate.getForObject(url, Map.class);
            
            log.info("微信 --看看换回来的 Mapdto2 dto2: {}",dto);
            
            if (dto != null && dto.get("ticket") != null) {
                ticket = String.valueOf(dto.get("ticket"));
            }
            log.info("微信 --看看换回来的 Mapdto2 ticket: {}",ticket);

            return ticket; // 返回jsapi_ticket
        } catch (Exception e) {
            log.error("wechatGetJsapiTicket 换取异常：{}",e);
            return null;
        }
    }

    

    public class WeChatJsApiTicket {
        private Integer errcode;    // 错误码（0成功）
        private String errmsg;      // 错误信息
        private String ticket;      // jsapi_ticket
        private Integer expires_in; // 有效期（秒）
        
        public Integer getErrcode() {
            return errcode;
        }
        public void setErrcode(Integer errcode) {
            this.errcode = errcode;
        }
        public String getErrmsg() {
            return errmsg;
        }
        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }
        public String getTicket() {
            return ticket;
        }
        public void setTicket(String ticket) {
            this.ticket = ticket;
        }
        public Integer getExpires_in() {
            return expires_in;
        }
        public void setExpires_in(Integer expires_in) {
            this.expires_in = expires_in;
        }
    }
}