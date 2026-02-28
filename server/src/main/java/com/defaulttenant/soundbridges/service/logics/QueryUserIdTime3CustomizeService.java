package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.entities.MaterialRecordFrequencyEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.domain.structure.RecentlyStructureStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0481B806CBDD1EED1F21958553624279; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_15666B645C786AEF0F6313CBBA53889B; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB; 
import com.defaulttenant.soundbridges.functional.wrapper.ExpressionWrapper; 
import com.defaulttenant.soundbridges.repository.QueryUserIdTime3CustomizeServiceMapper; 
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
public class QueryUserIdTime3CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private QueryUserIdTime3CustomizeServiceMapper queryUserIdTime3CustomizeServiceMapper;

    @Autowired
    private QueryNovelContentLengthCustomizeService queryNovelContentLengthCustomizeService;

    @Autowired
    private GetCateContent_ytCustomizeService getCateContent_ytCustomizeService;

    public RecentlyStructureStructure queryUserIdTime3() {
        List<AnonymousStructure_0481B806CBDD1EED1F21958553624279> res = new ArrayList<>();
        LambdaParamWrapper<Long> numTime = new LambdaParamWrapper<>(0L);
        LambdaParamWrapper<Long> freq = new LambdaParamWrapper<>(0L);
        Long mId = 0L;
        LambdaParamWrapper<AnonymousStructure_15666B645C786AEF0F6313CBBA53889B> res1 = new LambdaParamWrapper<>(new AnonymousStructure_15666B645C786AEF0F6313CBBA53889B());
        LambdaParamWrapper<MaterialDetailEntity> obj = new LambdaParamWrapper<>(new MaterialDetailEntity());
        LambdaParamWrapper<List<AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB>> numLIst = new LambdaParamWrapper<>(new ArrayList<>());
        LambdaParamWrapper<Long> num = new LambdaParamWrapper<>(0L);
        LambdaParamWrapper<ReadingMaterialCategoryEntity> cateObj = new LambdaParamWrapper<>(new ReadingMaterialCategoryEntity());
        LambdaParamWrapper<MaterialRecordFrequencyEntity> theOne = new LambdaParamWrapper<>(new MaterialRecordFrequencyEntity());
        LambdaParamWrapper<Long> nLength = new LambdaParamWrapper<>(0L);
        LambdaParamWrapper<String> process1 = new LambdaParamWrapper<>("");
        RecentlyStructureStructure result = new RecentlyStructureStructure();
        if (Buildins.function().hasValue(GlobalContext.getSessionVariable().currentUser.userId)) {
            res = queryUserIdTime3CustomizeServiceMapper.getAnonymousStructure_0481B806CBDD1EED1F21958553624279(GlobalContext.getSessionVariable().currentUser); 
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

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("输出time")).append(Buildins.function().toString(numTime.param)).append(Buildins.function().toString(",freq")).append(Buildins.function().toString(freq.param)).toString()));
                theOne.param = Buildins.function().listHead(Buildins.function().clone(res)).materialRecordFrequency; 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("判断小说和输出obj")).append(Buildins.function().toString(theOne.param)).toString()));
                if (Buildins.function().hasValue(theOne.param.targetId)) {
                    LCAP_LOGGER.info(Buildins.function().toString("进入小说"));
                    nLength.param = queryNovelContentLengthCustomizeService.queryNovelContentLength(theOne.param.targetId); 
                    if ((nLength.param.compareTo(0L) > 0)) {
                    } else {
                        result = Buildins.function().newWithInitiation(new RecentlyStructureStructure(), _bean1 -> {
    _bean1.readingName = null; 
    _bean1.process = null; 
    _bean1.sec = null; 
    _bean1.frequency = null; 
} ); 
                        return result;
                    } 

                    num.param = Buildins.function().length(Buildins.function().listFilter(res, (item1) -> (Buildins.function().hasValue(item1.materialRecordFrequency.targetId) && (Buildins.function().equals(item1.materialRecordFrequency.targetId, theOne.param.targetId))))); 
                } else {
                    mId = Buildins.function().listHead(res).materialRecordFrequency.materialId; 
                    if (Buildins.function().hasValue(mId)) {
                        res1.param = Buildins.function().listHead(queryUserIdTime3CustomizeServiceMapper.getAnonymousStructure_15666B645C786AEF0F6313CBBA53889B(mId)); 
                        if ((Buildins.function().hasValue(res1.param) && Buildins.function().hasValue(res1.param.materialDetail.id))) {
                        } else {
                            result = Buildins.function().newWithInitiation(new RecentlyStructureStructure(), _bean1 -> {
    _bean1.readingName = null; 
    _bean1.process = null; 
    _bean1.sec = null; 
    _bean1.frequency = null; 
} ); 
                            return result;
                        } 

                        obj.param = Buildins.function().clone(res1.param.materialDetail); 
                        if (Buildins.function().hasValue(obj.param.id)) {
                            num.param = 0L; 
                            Buildins.function().clear(numLIst.param, "deep");
                            numLIst.param = getCateContent_ytCustomizeService.getCateContent_yt(obj.param.category_id, null); 
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("输出numList")).append(Buildins.function().toString(numLIst.param)).toString()));
                            if ((Buildins.function().length(numLIst.param).compareTo(0L) > 0)) {
                                num.param = Buildins.function().length(Buildins.function().listFilter(numLIst.param, (item1) -> Buildins.function().hasValue(item1.materialRecordFrequency.id))); 
                            } else {
                            } 

                        } else {
                        } 

                    } else {
                        result = Buildins.function().newWithInitiation(new RecentlyStructureStructure(), _bean1 -> {
    _bean1.readingName = null; 
    _bean1.process = null; 
    _bean1.sec = null; 
    _bean1.frequency = null; 
} ); 
                        return result;
                    } 

                } 

                cateObj.param = ExpressionWrapper.matchExpression(Buildins.function().hasValue(theOne.param.targetId), _it0 -> {
    if (Buildins.function().equals(_it0, true)) {
        return Buildins.function().listHead(queryUserIdTime3CustomizeServiceMapper.getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(obj.param, theOne.param)).readingMaterialCategory;
    } 

    if (Buildins.function().equals(_it0, false)) {
        return Buildins.function().clone(res1.param.readingMaterialCategory);
    } 

    return new ReadingMaterialCategoryEntity();
} ); 
                if (Buildins.function().hasValue(cateObj.param.materialName)) {
                    if (Buildins.function().hasValue(theOne.param.targetId)) {
                        process1.param = ExpressionWrapper.matchExpression(((Buildins.function().equals(num.param, 0L)) || (Buildins.function().equals(nLength.param, 0L))), _it1 -> {
    if (Buildins.function().equals(_it1, true)) {
        return "0%";
    } 

    if (Buildins.function().equals(_it1, false)) {
        return Buildins.function().formatPercent((BigDecimal.valueOf(num.param).divide(BigDecimal.valueOf(nLength.param), MathContext.DECIMAL128)), 0L, false, false);
    } 

    return "";
} ); 
                    } else {
                        process1.param = ExpressionWrapper.matchExpression(((Buildins.function().equals(num.param, 0L)) || (Buildins.function().equals(Buildins.function().length(numLIst.param), 0L))), _it2 -> {
    if (Buildins.function().equals(_it2, true)) {
        return "0%";
    } 

    if (Buildins.function().equals(_it2, false)) {
        return Buildins.function().formatPercent((BigDecimal.valueOf(num.param).divide(BigDecimal.valueOf(Buildins.function().length(numLIst.param)), MathContext.DECIMAL128)), 0L, false, false);
    } 

    return "";
} ); 
                    } 

                    result = Buildins.function().newWithInitiation(new RecentlyStructureStructure(), _bean1 -> {
    _bean1.sec = numTime.param; 
    _bean1.frequency = freq.param; 
    _bean1.readingName = cateObj.param.materialName; 
    _bean1.image = cateObj.param.cover3; 
    _bean1.cId = cateObj.param.id; 
    _bean1.cateIndex = cateObj.param.category; 
    _bean1.process = process1.param; 
} ); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("userid:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("\nresult:")).append(Buildins.function().toString(result)).toString()));
                } else {
                    result = Buildins.function().newWithInitiation(new RecentlyStructureStructure(), _bean1 -> {
    _bean1.readingName = null; 
    _bean1.process = null; 
    _bean1.sec = null; 
    _bean1.frequency = null; 
} ); 
                } 

            } else {
                LCAP_LOGGER.info(Buildins.function().toString("查询记录录制列表为空"));
                result = Buildins.function().newWithInitiation(new RecentlyStructureStructure(), _bean1 -> {
    _bean1.readingName = null; 
    _bean1.process = null; 
    _bean1.sec = null; 
    _bean1.frequency = null; 
} ); 
            } 

        } else {
            LCAP_LOGGER.info(Buildins.function().toString("没有currentUserId"));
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
