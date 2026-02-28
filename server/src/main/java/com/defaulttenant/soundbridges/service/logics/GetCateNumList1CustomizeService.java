package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.MaterStructureStructure; 
import com.defaulttenant.soundbridges.domain.structure.NumStructureStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0481B806CBDD1EED1F21958553624279; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_92412C0C6B4CEB8EA395D73B61F48547; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B5D19BC3EC66A93E51CA2328B3A4E81D; 
import com.defaulttenant.soundbridges.functional.wrapper.ExpressionWrapper; 
import com.defaulttenant.soundbridges.repository.GetCateNumList1CustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import java.math.MathContext; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCateNumList1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCateNumList1CustomizeServiceMapper getCateNumList1CustomizeServiceMapper;

    @Autowired
    private GetCateContent_ytCustomizeService getCateContent_ytCustomizeService;

    @Autowired
    private QueryNovelContentLengthCustomizeService queryNovelContentLengthCustomizeService;

    public List<NumStructureStructure> getCateNumList1(MaterTypeEnum category) {
        List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> res = new ArrayList<>();
        LambdaParamWrapper<MaterStructureStructure> obj = new LambdaParamWrapper<>(new MaterStructureStructure());
        LambdaParamWrapper<List<AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB>> numLIst = new LambdaParamWrapper<>(new ArrayList<>());
        LambdaParamWrapper<Long> num = new LambdaParamWrapper<>(0L);
        List<NumStructureStructure> list = new ArrayList<>();
        List<AnonymousStructure_0481B806CBDD1EED1F21958553624279> res1 = new ArrayList<>();
        LambdaParamWrapper<Long> numLength = new LambdaParamWrapper<>(0L);
        LambdaParamWrapper<ZonedDateTime> updaeTime = new LambdaParamWrapper<>(ZonedDateTime.now());
        List<AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB> numList1 = new ArrayList<>();
        List<AnonymousStructure_0481B806CBDD1EED1F21958553624279> numList2 = new ArrayList<>();
        List<NumStructureStructure> result = new ArrayList<>();
        if (Buildins.function().hasValue(category)) {
            if ((Buildins.function().equals(category, MaterTypeEnum.FIELD_6))) {
                res = getCateNumList1CustomizeServiceMapper.getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719(category, GlobalContext.getSessionVariable().currentUser); 
            } else {
                res = getCateNumList1CustomizeServiceMapper.getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D7191(category); 
            } 

            if ((Buildins.function().notEquals(category, MaterTypeEnum.FIELD_4))) {
                if ((Buildins.function().length(res).compareTo(0L) > 0)) {
                    for (Long index = 0L; index < res.size(); index++) {
                        LambdaParamWrapper<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> item = new LambdaParamWrapper<>(res.get(index.intValue()));
                        num.param = 0L; 
                        Buildins.function().clear(numLIst.param, "deep");
                        Buildins.function().clear(updaeTime, "shallow");
                        numLIst.param = getCateContent_ytCustomizeService.getCateContent_yt(item.param.readingMaterialCategory.id, null); 
                        if ((Buildins.function().length(numLIst.param).compareTo(0L) > 0)) {
                            numList1 = Buildins.function().listFilter(numLIst.param, (item1) -> Buildins.function().hasValue(item1.materialRecordFrequency.id)); 
                            num.param = Buildins.function().length(numList1); 
                            if ((num.param.compareTo(0L) > 0)) {
                                updaeTime.param = Buildins.function().listHead(Buildins.function().listSort(Buildins.function().clone(numList1), (item1) -> Buildins.function().newWithInitiation(new AnonymousStructure_92412C0C6B4CEB8EA395D73B61F48547(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item1.materialRecordFrequency.updatedTime; 
} ))).materialRecordFrequency.updatedTime; 
                            } else {
                            } 

                        } else {
                        } 

                        obj.param = Buildins.function().newWithInitiation(new MaterStructureStructure(), _bean1 -> {
    _bean1.id = item.param.readingMaterialCategory.id; 
    _bean1.materialName = item.param.readingMaterialCategory.materialName; 
    _bean1.category = item.param.readingMaterialCategory.category; 
    _bean1.cover3 = item.param.readingMaterialCategory.cover3; 
} ); 
                        Buildins.function().add(list, Buildins.function().newWithInitiation(new NumStructureStructure(), _bean1 -> {
    _bean1.num = ExpressionWrapper.matchExpression(((Buildins.function().equals(num.param, 0L)) || (Buildins.function().equals(Buildins.function().length(numLIst.param), 0L))), _it0 -> {
    if (Buildins.function().equals(_it0, true)) {
        return 0L;
    } 

    if (Buildins.function().equals(_it0, false)) {
        return Buildins.function().convert((Buildins.function().fromString(Buildins.function().formatNumber((BigDecimal.valueOf(num.param).divide(BigDecimal.valueOf(Buildins.function().length(numLIst.param)), MathContext.DECIMAL128)), 2L, false, false, "prefix", ""), BigDecimal.class).multiply(BigDecimal.valueOf(100L))), Long.class);
    } 

    return 0L;
} ); 
    _bean1.readingMaterialCategory = obj.param; 
    _bean1.updateTime = ExpressionWrapper.matchExpression(Buildins.function().hasValue(updaeTime.param), _it1 -> {
    if (Buildins.function().equals(_it1, true)) {
        return updaeTime.param;
    } 

    if (Buildins.function().equals(_it1, false)) {
        return Buildins.function().alterDateTime(Buildins.function().currDateTime("global"), "Decrease", 2L, "year");
    } 

    return ZonedDateTime.now();
} ); 
} ));
                    } 

                    result = Buildins.function().listSort(list, (item) -> Buildins.function().newWithInitiation(new AnonymousStructure_92412C0C6B4CEB8EA395D73B61F48547(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item.updateTime; 
} ), (item) -> Buildins.function().newWithInitiation(new AnonymousStructure_B5D19BC3EC66A93E51CA2328B3A4E81D(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item.num; 
} )); 
                } else {
                } 

            } else {
                res1 = Buildins.function().listFilter(getCateNumList1CustomizeServiceMapper.getAnonymousStructure_0481B806CBDD1EED1F21958553624279(GlobalContext.getSessionVariable().currentUser), (item) -> Buildins.function().hasValue(item.materialRecordFrequency.targetId)); 
                for (Long index = 0L; index < res.size(); index++) {
                    LambdaParamWrapper<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> item = new LambdaParamWrapper<>(res.get(index.intValue()));
                    num.param = 0L; 
                    Buildins.function().clear(numLIst.param, "deep");
                    Buildins.function().clear(updaeTime, "shallow");
                    numLength.param = queryNovelContentLengthCustomizeService.queryNovelContentLength(item.param.readingMaterialCategory.id); 
                    if ((numLength.param.compareTo(0L) > 0)) {
                        numList2 = Buildins.function().listFilter(res1, (item1) -> (Buildins.function().equals(item1.materialRecordFrequency.targetId, item.param.readingMaterialCategory.id))); 
                        num.param = Buildins.function().length(numList2); 
                        if ((num.param.compareTo(0L) > 0)) {
                            updaeTime.param = Buildins.function().listHead(Buildins.function().listSort(Buildins.function().clone(numList2), (item1) -> Buildins.function().newWithInitiation(new AnonymousStructure_92412C0C6B4CEB8EA395D73B61F48547(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item1.materialRecordFrequency.updatedTime; 
} ))).materialRecordFrequency.updatedTime; 
                        } else {
                        } 

                    } else {
                    } 

                    obj.param = Buildins.function().newWithInitiation(new MaterStructureStructure(), _bean1 -> {
    _bean1.id = item.param.readingMaterialCategory.id; 
    _bean1.materialName = item.param.readingMaterialCategory.materialName; 
    _bean1.category = item.param.readingMaterialCategory.category; 
    _bean1.cover3 = item.param.readingMaterialCategory.cover3; 
} ); 
                    Buildins.function().add(list, Buildins.function().newWithInitiation(new NumStructureStructure(), _bean1 -> {
    _bean1.num = ExpressionWrapper.matchExpression(((Buildins.function().equals(num.param, 0L)) || (Buildins.function().equals(numLength.param, 0L))), _it2 -> {
    if (Buildins.function().equals(_it2, true)) {
        return 0L;
    } 

    if (Buildins.function().equals(_it2, false)) {
        return Buildins.function().convert((Buildins.function().fromString(Buildins.function().formatNumber((BigDecimal.valueOf(num.param).divide(BigDecimal.valueOf(numLength.param), MathContext.DECIMAL128)), 2L, false, false, "prefix", ""), BigDecimal.class).multiply(BigDecimal.valueOf(100L))), Long.class);
    } 

    return 0L;
} ); 
    _bean1.readingMaterialCategory = obj.param; 
    _bean1.updateTime = ExpressionWrapper.matchExpression(Buildins.function().hasValue(updaeTime.param), _it3 -> {
    if (Buildins.function().equals(_it3, true)) {
        return updaeTime.param;
    } 

    if (Buildins.function().equals(_it3, false)) {
        return Buildins.function().alterDateTime(Buildins.function().currDateTime("global"), "Decrease", 2L, "year");
    } 

    return ZonedDateTime.now();
} ); 
} ));
                } 

                result = Buildins.function().listSort(list, (item) -> Buildins.function().newWithInitiation(new AnonymousStructure_92412C0C6B4CEB8EA395D73B61F48547(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item.updateTime; 
} ), (item) -> Buildins.function().newWithInitiation(new AnonymousStructure_B5D19BC3EC66A93E51CA2328B3A4E81D(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item.num; 
} )); 
            } 

        } else {
            res = getCateNumList1CustomizeServiceMapper.getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D7192(); 
            num.param = 0L; 
            if ((Buildins.function().length(res).compareTo(0L) > 0)) {
                for (Long index = 0L; index < res.size(); index++) {
                    LambdaParamWrapper<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> item = new LambdaParamWrapper<>(res.get(index.intValue()));
                    num.param = 0L; 
                    Buildins.function().clear(numLIst.param, "deep");
                    Buildins.function().clear(updaeTime, "shallow");
                    numLIst.param = getCateContent_ytCustomizeService.getCateContent_yt(item.param.readingMaterialCategory.id, null); 
                    if ((Buildins.function().length(numLIst.param).compareTo(0L) > 0)) {
                        numList1 = Buildins.function().listFilter(numLIst.param, (item1) -> Buildins.function().hasValue(item1.materialRecordFrequency.id)); 
                        num.param = Buildins.function().length(numList1); 
                        if ((num.param.compareTo(0L) > 0)) {
                            updaeTime.param = Buildins.function().listHead(Buildins.function().listSort(Buildins.function().clone(numList1), (item1) -> Buildins.function().newWithInitiation(new AnonymousStructure_92412C0C6B4CEB8EA395D73B61F48547(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item1.materialRecordFrequency.updatedTime; 
} ))).materialRecordFrequency.updatedTime; 
                        } else {
                        } 

                    } else {
                    } 

                    obj.param = Buildins.function().newWithInitiation(new MaterStructureStructure(), _bean1 -> {
    _bean1.id = item.param.readingMaterialCategory.id; 
    _bean1.materialName = item.param.readingMaterialCategory.materialName; 
    _bean1.category = item.param.readingMaterialCategory.category; 
    _bean1.cover3 = item.param.readingMaterialCategory.cover3; 
} ); 
                    Buildins.function().add(list, Buildins.function().newWithInitiation(new NumStructureStructure(), _bean1 -> {
    _bean1.num = ExpressionWrapper.matchExpression(((Buildins.function().equals(num.param, 0L)) || (Buildins.function().equals(Buildins.function().length(numLIst.param), 0L))), _it4 -> {
    if (Buildins.function().equals(_it4, true)) {
        return 0L;
    } 

    if (Buildins.function().equals(_it4, false)) {
        return Buildins.function().convert((Buildins.function().fromString(Buildins.function().formatNumber((BigDecimal.valueOf(num.param).divide(BigDecimal.valueOf(Buildins.function().length(numLIst.param)), MathContext.DECIMAL128)), 2L, false, false, "prefix", ""), BigDecimal.class).multiply(BigDecimal.valueOf(100L))), Long.class);
    } 

    return 0L;
} ); 
    _bean1.readingMaterialCategory = obj.param; 
    _bean1.updateTime = ExpressionWrapper.matchExpression(Buildins.function().hasValue(updaeTime.param), _it5 -> {
    if (Buildins.function().equals(_it5, true)) {
        return updaeTime.param;
    } 

    if (Buildins.function().equals(_it5, false)) {
        return Buildins.function().alterDateTime(Buildins.function().currDateTime("global"), "Decrease", 2L, "year");
    } 

    return ZonedDateTime.now();
} ); 
} ));
                } 

                result = Buildins.function().listSort(list, (item) -> Buildins.function().newWithInitiation(new AnonymousStructure_92412C0C6B4CEB8EA395D73B61F48547(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item.updateTime; 
} ), (item) -> Buildins.function().newWithInitiation(new AnonymousStructure_B5D19BC3EC66A93E51CA2328B3A4E81D(), _bean1 -> {
    _bean1.asc = false; 
    _bean1.by = item.num; 
} )); 
            } else {
            } 

        } 

        if (((Buildins.function().equals(category, MaterTypeEnum.FIELD_6)) && (Buildins.function().notEquals(result, null)))) {
            if ((Buildins.function().length(result).compareTo(0L) <= 0)) {
                result = Buildins.function().newWithInitiation(new ArrayList<NumStructureStructure>(), _list1 -> {
    _list1.add(Buildins.function().newWithInitiation(new NumStructureStructure(), _bean2 -> {
    _bean2.readingMaterialCategory = Buildins.function().newWithInitiation(new MaterStructureStructure(), _bean3 -> {
    _bean3.cover3 = "https://minio-api.cmic.site/lowcode-static/user/defaulttenant/1761895920216_2996e21516904ddda7675e00798b3280.png"; 
    _bean3.materialName = "新增用语"; 
    _bean3.category = MaterTypeEnum.FIELD_6; 
} ); 
    _bean2.num = 0L; 
    _bean2.updateTime = null; 
} ));
} ); 
            } else {
                Buildins.function().insert(result, 0L, Buildins.function().newWithInitiation(new NumStructureStructure(), _bean1 -> {
    _bean1.readingMaterialCategory = Buildins.function().newWithInitiation(new MaterStructureStructure(), _bean2 -> {
    _bean2.cover3 = "https://minio-api.cmic.site/lowcode-static/user/defaulttenant/1761895920216_2996e21516904ddda7675e00798b3280.png"; 
    _bean2.materialName = "新增用语"; 
    _bean2.category = MaterTypeEnum.FIELD_6; 
} ); 
    _bean1.num = 0L; 
    _bean1.updateTime = null; 
} ));
            } 

        } else {
        } 

        return result;
    } 

}
