package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.MaterStructureStructure; 
import com.defaulttenant.soundbridges.domain.structure.NumStructureStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0481B806CBDD1EED1F21958553624279; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B5D19BC3EC66A93E51CA2328B3A4E81D; 
import com.defaulttenant.soundbridges.functional.wrapper.ExpressionWrapper; 
import com.defaulttenant.soundbridges.repository.GetCateNumListCustomizeServiceMapper; 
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
public class GetCateNumListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCateNumListCustomizeServiceMapper getCateNumListCustomizeServiceMapper;

    @Autowired
    private GetCateContent_ytCustomizeService getCateContent_ytCustomizeService;

    @Autowired
    private QueryNovelContentLengthCustomizeService queryNovelContentLengthCustomizeService;

    public List<NumStructureStructure> getCateNumList(MaterTypeEnum category) {
        List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> res = new ArrayList<>();
        LambdaParamWrapper<MaterStructureStructure> obj = new LambdaParamWrapper<>(new MaterStructureStructure());
        LambdaParamWrapper<List<AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB>> numLIst = new LambdaParamWrapper<>(new ArrayList<>());
        LambdaParamWrapper<Long> num = new LambdaParamWrapper<>(0L);
        List<NumStructureStructure> list = new ArrayList<>();
        List<AnonymousStructure_0481B806CBDD1EED1F21958553624279> res1 = new ArrayList<>();
        LambdaParamWrapper<Long> numLength = new LambdaParamWrapper<>(0L);
        List<NumStructureStructure> result = new ArrayList<>();
        if (Buildins.function().hasValue(category)) {
            if ((Buildins.function().equals(category, MaterTypeEnum.FIELD_6))) {
                res = getCateNumListCustomizeServiceMapper.getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719(category, GlobalContext.getSessionVariable().currentUser); 
            } else {
                res = getCateNumListCustomizeServiceMapper.getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D7191(category); 
            } 

            if ((Buildins.function().notEquals(category, MaterTypeEnum.FIELD_4))) {
                if ((Buildins.function().length(res).compareTo(0L) > 0)) {
                    for (Long index = 0L; index < res.size(); index++) {
                        LambdaParamWrapper<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> item = new LambdaParamWrapper<>(res.get(index.intValue()));
                        num.param = 0L; 
                        Buildins.function().clear(numLIst.param, "deep");
                        numLIst.param = getCateContent_ytCustomizeService.getCateContent_yt(item.param.readingMaterialCategory.id, null); 
                        if ((Buildins.function().length(numLIst.param).compareTo(0L) > 0)) {
                            num.param = Buildins.function().length(Buildins.function().listFilter(numLIst.param, (item1) -> Buildins.function().hasValue(item1.materialRecordFrequency.id))); 
                        } else {
                        } 

                        obj.param = Buildins.function().newWithInitiation(new MaterStructureStructure(), _bean1 -> {
    _bean1.id = item.param.readingMaterialCategory.id; 
    _bean1.materialName = item.param.readingMaterialCategory.materialName; 
    _bean1.category = item.param.readingMaterialCategory.category; 
    _bean1.cover3 = item.param.readingMaterialCategory.cover3; 
} ); 
                        Buildins.function().add(list, Buildins.function().newWithInitiation(new NumStructureStructure(), _bean1 -> {
    _bean1.readingMaterialCategory = obj.param; 
    _bean1.num = ExpressionWrapper.matchExpression(((Buildins.function().equals(num.param, 0L)) || (Buildins.function().equals(Buildins.function().length(numLIst.param), 0L))), _it0 -> {
    if (Buildins.function().equals(_it0, true)) {
        return 0L;
    } 

    if (Buildins.function().equals(_it0, false)) {
        return Buildins.function().convert((Buildins.function().fromString(Buildins.function().formatNumber((BigDecimal.valueOf(num.param).divide(BigDecimal.valueOf(Buildins.function().length(numLIst.param)), MathContext.DECIMAL128)), 2L, false, false, "prefix", ""), BigDecimal.class).multiply(BigDecimal.valueOf(100L))), Long.class);
    } 

    return 0L;
} ); 
} ));
                    } 

                    result = Buildins.function().listSort(list, (item) -> Buildins.function().newWithInitiation(new AnonymousStructure_B5D19BC3EC66A93E51CA2328B3A4E81D(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item.num; 
} )); 
                } else {
                } 

            } else {
                res1 = Buildins.function().listFilter(getCateNumListCustomizeServiceMapper.getAnonymousStructure_0481B806CBDD1EED1F21958553624279(GlobalContext.getSessionVariable().currentUser), (item) -> Buildins.function().hasValue(item.materialRecordFrequency.targetId)); 
                for (Long index = 0L; index < res.size(); index++) {
                    LambdaParamWrapper<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> item = new LambdaParamWrapper<>(res.get(index.intValue()));
                    num.param = 0L; 
                    Buildins.function().clear(numLIst.param, "deep");
                    numLength.param = queryNovelContentLengthCustomizeService.queryNovelContentLength(item.param.readingMaterialCategory.id); 
                    if ((numLength.param.compareTo(0L) > 0)) {
                        num.param = Buildins.function().length(Buildins.function().listFilter(res1, (item1) -> (Buildins.function().equals(item1.materialRecordFrequency.targetId, item.param.readingMaterialCategory.id)))); 
                    } else {
                    } 

                    obj.param = Buildins.function().newWithInitiation(new MaterStructureStructure(), _bean1 -> {
    _bean1.id = item.param.readingMaterialCategory.id; 
    _bean1.materialName = item.param.readingMaterialCategory.materialName; 
    _bean1.category = item.param.readingMaterialCategory.category; 
    _bean1.cover3 = item.param.readingMaterialCategory.cover3; 
} ); 
                    Buildins.function().add(list, Buildins.function().newWithInitiation(new NumStructureStructure(), _bean1 -> {
    _bean1.readingMaterialCategory = obj.param; 
    _bean1.num = ExpressionWrapper.matchExpression(((Buildins.function().equals(num.param, 0L)) || (Buildins.function().equals(numLength.param, 0L))), _it1 -> {
    if (Buildins.function().equals(_it1, true)) {
        return 0L;
    } 

    if (Buildins.function().equals(_it1, false)) {
        return Buildins.function().convert((Buildins.function().fromString(Buildins.function().formatNumber((BigDecimal.valueOf(num.param).divide(BigDecimal.valueOf(numLength.param), MathContext.DECIMAL128)), 2L, false, false, "prefix", ""), BigDecimal.class).multiply(BigDecimal.valueOf(100L))), Long.class);
    } 

    return 0L;
} ); 
} ));
                } 

                result = Buildins.function().listSort(list, (item) -> Buildins.function().newWithInitiation(new AnonymousStructure_B5D19BC3EC66A93E51CA2328B3A4E81D(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item.num; 
} )); 
            } 

        } else {
            res = getCateNumListCustomizeServiceMapper.getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D7192(); 
            num.param = 0L; 
            if ((Buildins.function().length(res).compareTo(0L) > 0)) {
                for (Long index = 0L; index < res.size(); index++) {
                    LambdaParamWrapper<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> item = new LambdaParamWrapper<>(res.get(index.intValue()));
                    num.param = 0L; 
                    Buildins.function().clear(numLIst.param, "deep");
                    numLIst.param = getCateContent_ytCustomizeService.getCateContent_yt(item.param.readingMaterialCategory.id, null); 
                    if ((Buildins.function().length(numLIst.param).compareTo(0L) > 0)) {
                        num.param = Buildins.function().length(Buildins.function().listFilter(numLIst.param, (item1) -> Buildins.function().hasValue(item1.materialRecordFrequency.id))); 
                    } else {
                    } 

                    obj.param = Buildins.function().newWithInitiation(new MaterStructureStructure(), _bean1 -> {
    _bean1.id = item.param.readingMaterialCategory.id; 
    _bean1.materialName = item.param.readingMaterialCategory.materialName; 
    _bean1.category = item.param.readingMaterialCategory.category; 
    _bean1.cover3 = item.param.readingMaterialCategory.cover3; 
} ); 
                    Buildins.function().add(list, Buildins.function().newWithInitiation(new NumStructureStructure(), _bean1 -> {
    _bean1.readingMaterialCategory = obj.param; 
    _bean1.num = ExpressionWrapper.matchExpression(((Buildins.function().equals(num.param, 0L)) || (Buildins.function().equals(Buildins.function().length(numLIst.param), 0L))), _it2 -> {
    if (Buildins.function().equals(_it2, true)) {
        return 0L;
    } 

    if (Buildins.function().equals(_it2, false)) {
        return Buildins.function().convert((Buildins.function().fromString(Buildins.function().formatNumber((BigDecimal.valueOf(num.param).divide(BigDecimal.valueOf(Buildins.function().length(numLIst.param)), MathContext.DECIMAL128)), 2L, false, false, "prefix", ""), BigDecimal.class).multiply(BigDecimal.valueOf(100L))), Long.class);
    } 

    return 0L;
} ); 
} ));
                } 

                result = Buildins.function().listSort(list, (item) -> Buildins.function().newWithInitiation(new AnonymousStructure_B5D19BC3EC66A93E51CA2328B3A4E81D(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item.num; 
} )); 
            } else {
            } 

        } 

        return result;
    } 

}
