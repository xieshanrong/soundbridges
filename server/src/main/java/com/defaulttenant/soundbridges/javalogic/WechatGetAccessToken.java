package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import com.defaulttenant.soundbridges.util.ExtendMappingJackson2HttpMessageConverter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

//TODO：可在此处引入通用的工具类

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class WechatGetAccessToken {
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
    // Java示例：获取access_token
    private static final Logger log = LoggerFactory.getLogger("LCAP_EXTENSION_LOGGER");
    // private static final Logger log = LoggerFactory.getLogger(WechatGetAccessToken.class);
    
    @Value("${custom.miniProgramAppId}")
    private String miniProgramAppId;

    @Value("${custom.miniProgramAppSecret}")
    private String miniProgramAppSecret;

    private static final String DEFAULT_FRONTEND = "wechat";
    private static long last_time;
    private static String access_token;
    private static final long ACCESS_TOKEN_DURATION = 300000;

    public String wechatGetAccessToken(){
        try {
            //请求对象
            RestTemplate restTemplate = new RestTemplate();
            //入参
            Map<String, String> requestParamMap = new HashMap<>();
            requestParamMap.put("appid", miniProgramAppId);
            requestParamMap.put("secret", miniProgramAppSecret);

            restTemplate.getMessageConverters().add(0, new StringHttpMessageConverter(Charset.forName("UTF-8")));
            restTemplate.getMessageConverters().add(new ExtendMappingJackson2HttpMessageConverter());

            String accessToken = null;
            if ((System.currentTimeMillis() - last_time) > ACCESS_TOKEN_DURATION || Objects.isNull(access_token)) {
                // WechatShareDTO dto = restTemplate.getForObject("https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid={appid}&secret={secret}", WechatShareDTO.class, requestParamMap);
                Map dto = restTemplate.getForObject("https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid={appid}&secret={secret}", Map.class, requestParamMap);
                log.info("微信 --看看换回来的 Mapdto1: {}",dto);
                if (dto != null && dto.get("access_token") != null) {
                    access_token = String.valueOf(dto.get("access_token"));
                    accessToken = access_token;
                    last_time = System.currentTimeMillis();
                }
                log.info("微信 --看看换回来的 Mapdto1 accessToken: {}",accessToken);
            }

            return accessToken;
        } catch (Exception e) {
            log.error("wechatGetAccessToken换取异常",e);
            return null;
        }
    }

    

    public static class WechatShareDTO {
        String access_token;
        String ticket;

        public String getAccess_token() {
            return access_token;
        }

        public void setAccess_token(String access_token) {
            this.access_token = access_token;
        }

        public String getTicket() {
            return ticket;
        }

        public void setTicket(String ticket) {
            this.ticket = ticket;
        }
    }
}