package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.domain.structure.RecentlyStructureStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0481B806CBDD1EED1F21958553624279; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C39ED7CEC5487479E2775D92C703BD66; 
import com.defaulttenant.soundbridges.functional.wrapper.ExpressionWrapper; 
import com.defaulttenant.soundbridges.repository.QueryUserIdTimeCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import java.math.MathContext; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class QueryUserIdTimeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private QueryUserIdTimeCustomizeServiceMapper queryUserIdTimeCustomizeServiceMapper;

    @Autowired
    private GetCateContent_ytCustomizeService getCateContent_ytCustomizeService;

    public RecentlyStructureStructure queryUserIdTime() {
        List<AnonymousStructure_0481B806CBDD1EED1F21958553624279> res = new ArrayList<>();
        LambdaParamWrapper<Long> numTime = new LambdaParamWrapper<>(0L);
        LambdaParamWrapper<Long> freq = new LambdaParamWrapper<>(0L);
        Long mId = 0L;
        List<AnonymousStructure_C39ED7CEC5487479E2775D92C703BD66> res1 = new ArrayList<>();
        MaterialDetailEntity obj = new MaterialDetailEntity();
        LambdaParamWrapper<List<AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB>> numLIst = new LambdaParamWrapper<>(new ArrayList<>());
        LambdaParamWrapper<Long> num = new LambdaParamWrapper<>(0L);
        LambdaParamWrapper<ReadingMaterialCategoryEntity> cateObj = new LambdaParamWrapper<>(new ReadingMaterialCategoryEntity());
        RecentlyStructureStructure result = new RecentlyStructureStructure();
        if (Buildins.function().hasValue(GlobalContext.getSessionVariable().currentUser.userId)) {
            res = queryUserIdTimeCustomizeServiceMapper.getAnonymousStructure_0481B806CBDD1EED1F21958553624279(GlobalContext.getSessionVariable().currentUser); 
            if ((Buildins.function().length(res).compareTo(0L) > 0)) {
                numTime.param = 0L; 
                freq.param = 0L; 
                for (Long index = 0L; index < res.size(); index++) {
                    AnonymousStructure_0481B806CBDD1EED1F21958553624279 item = res.get(index.intValue());
                    if (Buildins.function().hasValue(item.materialRecordFrequency.recordDuration)) {
                        numTime.param = (numTime.param + item.materialRecordFrequency.recordDuration); 
                    } else {
                    } 

                    if (Buildins.function().hasValue(item.materialRecordFrequency.frequency)) {
                        freq.param = (freq.param + item.materialRecordFrequency.frequency); 
                    } else {
                    } 

                } 

                mId = Buildins.function().listHead(res).materialRecordFrequency.materialId; 
                if (Buildins.function().hasValue(mId)) {
                    res1 = queryUserIdTimeCustomizeServiceMapper.getAnonymousStructure_C39ED7CEC5487479E2775D92C703BD66(mId); 
                    if ((Buildins.function().length(res1).compareTo(0L) > 0)) {
                        obj = Buildins.function().listHead(res1).materialDetail; 
                        num.param = 0L; 
                        Buildins.function().clear(numLIst.param, "deep");
                        numLIst.param = getCateContent_ytCustomizeService.getCateContent_yt(obj.category_id, null); 
                        if ((Buildins.function().length(numLIst.param).compareTo(0L) > 0)) {
                            num.param = Buildins.function().length(Buildins.function().listFilter(numLIst.param, (item1) -> Buildins.function().hasValue(item1.materialRecordFrequency.id))); 
                        } else {
                        } 

                    } else {
                    } 

                } else {
                } 

                cateObj.param = Buildins.function().listHead(queryUserIdTimeCustomizeServiceMapper.getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(obj)).readingMaterialCategory; 
                if (Buildins.function().hasValue(cateObj.param.materialName)) {
                    result = Buildins.function().newWithInitiation(new RecentlyStructureStructure(), _bean1 -> {
    _bean1.process = ExpressionWrapper.matchExpression(((Buildins.function().equals(num.param, 0L)) || (Buildins.function().equals(Buildins.function().length(numLIst.param), 0L))), _it0 -> {
    if (Buildins.function().equals(_it0, true)) {
        return "0%";
    } 

    if (Buildins.function().equals(_it0, false)) {
        return Buildins.function().formatPercent((BigDecimal.valueOf(num.param).divide(BigDecimal.valueOf(Buildins.function().length(numLIst.param)), MathContext.DECIMAL128)), 0L, false, false);
    } 

    return "";
} ); 
    _bean1.sec = numTime.param; 
    _bean1.frequency = freq.param; 
    _bean1.readingName = cateObj.param.materialName; 
    _bean1.image = cateObj.param.cover3; 
    _bean1.cId = cateObj.param.id; 
    _bean1.cateIndex = cateObj.param.category; 
} ); 
                } else {
                    result = Buildins.function().newWithInitiation(new RecentlyStructureStructure(), _bean1 -> {
    _bean1.readingName = null; 
    _bean1.process = null; 
    _bean1.sec = null; 
    _bean1.frequency = null; 
} ); 
                } 

            } else {
                result = Buildins.function().newWithInitiation(new RecentlyStructureStructure(), _bean1 -> {
    _bean1.readingName = null; 
    _bean1.process = null; 
    _bean1.sec = null; 
    _bean1.frequency = null; 
} ); 
            } 

        } else {
            result = Buildins.function().newWithInitiation(new RecentlyStructureStructure(), _bean1 -> {
    _bean1.readingName = null; 
    _bean1.process = null; 
    _bean1.sec = null; 
    _bean1.frequency = null; 
} ); 
        } 

        return result;
    } 

}
