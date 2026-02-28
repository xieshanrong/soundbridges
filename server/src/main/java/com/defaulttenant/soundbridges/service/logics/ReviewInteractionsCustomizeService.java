package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReviewInteractionsEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.FeedbackTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ReactionTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4990AA6D71E6B543C57878365FCFC914; 
import com.defaulttenant.soundbridges.repository.ReviewInteractionsCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.ReviewInteractionsEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ReviewInteractionsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ReviewInteractionsCustomizeServiceMapper reviewInteractionsCustomizeServiceMapper;

    @Autowired
    private ReviewInteractionsEntityService reviewInteractionsEntityService;

    public StandardReturnStructure reviewInteractions(String id, String content, FeedbackTypeEnum feedbackType, ReactionTypeEnum reaction) {
        LambdaParamWrapper<FeedbackTypeEnum> feedbackTypeWrapper = new LambdaParamWrapper<>(feedbackType);
        LambdaParamWrapper<ReactionTypeEnum> reactionWrapper = new LambdaParamWrapper<>(reaction);
        LambdaParamWrapper<String> userid = new LambdaParamWrapper<>("");
        List<ReviewInteractionsEntity> reviewList = new ArrayList<>();
        LambdaParamWrapper<Long> intId = new LambdaParamWrapper<>(0L);
        ReviewInteractionsEntity po = new ReviewInteractionsEntity();
        ReviewInteractionsEntity head = new ReviewInteractionsEntity();
        List<AnonymousStructure_4990AA6D71E6B543C57878365FCFC914> contentList = new ArrayList<>();
        StandardReturnStructure result = new StandardReturnStructure();
        if (Buildins.function().hasValue(id)) {
            intId.param = Buildins.function().convert(id, Long.class); 
            userid.param = GlobalContext.getSessionVariable().currentUser.userId; 
            contentList = reviewInteractionsCustomizeServiceMapper.getAnonymousStructure_4990AA6D71E6B543C57878365FCFC914(intId.param, userid.param); 
            if ((Buildins.function().length(contentList).compareTo(0L) > 0)) {
                reviewList = Buildins.function().listTransform(reviewInteractionsCustomizeServiceMapper.getAnonymousStructure_84AC4323CB8FF686BCCB68515097CD41(intId.param, userid.param), (item) -> item.reviewInteractions); 
                if ((Buildins.function().length(reviewList).compareTo(0L) > 0)) {
                    head = Buildins.function().listHead(reviewList); 
                    if (Buildins.function().hasValue(content)) {
                        head.hasCommented = "0"; 
                        head.commentText = content; 
                        head.feedbackType = feedbackTypeWrapper.param; 

                    } else {
                    } 

                    if (Buildins.function().hasValue(reactionWrapper.param)) {
                        head.reaction = reactionWrapper.param; 

                    } else {
                    } 

                    reviewInteractionsEntityService.update(head, null);
                } else {
                    po = Buildins.function().newWithInitiation(new ReviewInteractionsEntity(), _bean1 -> {
    _bean1.reviewId = intId.param; 
    _bean1.userId = userid.param; 
    _bean1.reaction = reactionWrapper.param; 
    _bean1.feedbackType = feedbackTypeWrapper.param; 
} ); 
                    if (Buildins.function().hasValue(content)) {
                        po.hasCommented = "0"; 
                        po.commentText = content; 
                    } else {
                    } 

                    reviewInteractionsEntityService.create(po);
                } 

                result.code = "0"; 
                result.msg = "成功"; 

            } else {
                result.code = "1"; 
                result.msg = "该数据不属于你"; 

            } 

        } else {
            result.code = "1"; 
            result.msg = "id不能为空"; 

        } 

        return result;
    } 

}
