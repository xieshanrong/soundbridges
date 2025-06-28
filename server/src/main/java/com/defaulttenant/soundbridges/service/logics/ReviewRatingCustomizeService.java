package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ApiReturnOfChatCompletionsStructure; 
import org.springframework.stereotype.Service; 
import com.google.common.collect.Lists; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.domain.structure.ReviewRatingRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ChatChoicesStructure; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class ReviewRatingCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CalculateSingleScoreCustomizeService calculateSingleScoreCustomizeService;

    @Autowired
    private ChatCompletionsCustomizeService chatCompletionsCustomizeService;

    public ReviewRatingRspStructure reviewRating(String content, String audioRspUrl, String text) {
        LambdaParamWrapper<String> contentWrapper = new LambdaParamWrapper<>(content);
        LambdaParamWrapper<String> audioRspUrlWrapper = new LambdaParamWrapper<>(audioRspUrl);
        String scoreRsp = "";
        ApiReturnOfChatCompletionsStructure completeRsp = new ApiReturnOfChatCompletionsStructure();
        ChatChoicesStructure choice = new ChatChoicesStructure();
        ReviewRatingRspStructure result = new ReviewRatingRspStructure();
        scoreRsp = calculateSingleScoreCustomizeService.calculateSingleScore(contentWrapper.param, text); 
        result.score = scoreRsp; 
        completeRsp = LogicCallUtils.<ApiReturnOfChatCompletionsStructure>callWithError(() -> chatCompletionsCustomizeService.chatCompletions(contentWrapper.param, audioRspUrlWrapper.param), false, null, Lists.newArrayList()); 
        if ((CommonFunctionUtil.length(completeRsp.choices).compareTo(0L) > 0)) {
            choice = CommonFunctionUtil.listHead(completeRsp.choices); 
            result.content = choice.message.content; 
        } else {
        } 

        return result;
    } 

}
