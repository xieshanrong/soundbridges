package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetAiConversationsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    public String getAiConversations(String question) {
        String result = "";
{
            String _it0 = question;
            if (CommonFunctionUtil.equals(_it0, "我想去动物园")) {
                result = "完美发音： “我” (wǒ)、“去” (qù)  \n待优化： “动物园” (dòng wù yuán)  \n- 【洞】需延长鼻音（当前0.2s<标准0.5s）  \n- 【物】嘴角未收圆（参考嘴型）  \n# 综合得分71 "; 
            } else if (CommonFunctionUtil.equals(_it0, "老师，我想去吃饭")) {
                result = "“老师”发音完美，“吃饭”的“ch”稍用力就更好了\n#综合得分：85 | 等级：沟通达人"; 
            } else if (CommonFunctionUtil.equals(_it0, "请问这件红色衬衫多少钱？")) {
                result = "#综合得分：68\n**亮点锁定**：  \n  - “红色”(hóng sè) 声调完美匹配！  \n  - “钱”(qián) 字发音清晰度达92分  \n**重点突破**：  \n  - 【衬衫】(chèn shān)：  \n    “ch” 送气不足\n    sh” 舌面抬升高度差1.5mm  \n  - 【多少】(duō shao)：  \n    “duo” 口型未圆唇（检测到嘴角拉伸不足）  "; 
            } else {
                result = "服务器繁忙，请稍后再试试！"; 
            } 

        } 
        return result;
    } 

}
