package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.ReviewRatingRspStructure; 
import com.defaulttenant.soundbridges.javalogic.CompareToService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ReviewRatingCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CalculateSingleScoreCustomizeService calculateSingleScoreCustomizeService;

    @Autowired
    private CompareToService compareToService;

    public ReviewRatingRspStructure reviewRating(String content, String audioRspUrl, String text) {
        String scoreRsp = "";
        String completeRsp = "";
        String choice = "";
        BigDecimal score = BigDecimal.ZERO;
        String res = "";
        ReviewRatingRspStructure result = new ReviewRatingRspStructure();
        scoreRsp = calculateSingleScoreCustomizeService.calculateSingleScore(content, text); 
        score = Buildins.function().convert(scoreRsp, BigDecimal.class); 
        res = compareToService.compareTo(score); 
        result.score = scoreRsp; 
        result.content = res; 

        return result;
    } 

}
