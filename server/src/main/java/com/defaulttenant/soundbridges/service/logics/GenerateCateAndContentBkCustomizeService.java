package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F; 
import com.defaulttenant.soundbridges.repository.GenerateCateAndContentBkCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.MaterialDetailEntityService; 
import com.defaulttenant.soundbridges.service.entities.ReadingMaterialCategoryEntityService; 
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
public class GenerateCateAndContentBkCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GenerateCateAndContentBkCustomizeServiceMapper generateCateAndContentBkCustomizeServiceMapper;

    @Autowired
    private ReadingMaterialCategoryEntityService readingMaterialCategoryEntityService;

    @Autowired
    private MaterialDetailEntityService materialDetailEntityService;

    public StandardReturnStructure generateCateAndContentBk() {
        List<SoundMaterialConfigEntity> materialList = new ArrayList<>();
        ReadingMaterialCategoryEntity po = new ReadingMaterialCategoryEntity();
        ReadingMaterialCategoryEntity res = new ReadingMaterialCategoryEntity();
        List<ReadingMaterialCategoryEntity> list = new ArrayList<>();
        List<AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F> contentList = new ArrayList<>();
        MaterialDetailEntity detail = new MaterialDetailEntity();
        List<AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F> splitList = new ArrayList<>();
        List<MaterialDetailEntity> insertDetailList = new ArrayList<>();
        Long start = 0L;
        Long end = 0L;
        LambdaParamWrapper<String> userid = new LambdaParamWrapper<>("");
        List<ReadingMaterialCategoryEntity> readMaterialList = new ArrayList<>();
        StandardReturnStructure result = new StandardReturnStructure();
        userid.param = GlobalContext.getSessionVariable().currentUser.userId; 
        readMaterialList = Buildins.function().listTransform(generateCateAndContentBkCustomizeServiceMapper.getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(userid.param), (item) -> item.readingMaterialCategory); 
        if ((Buildins.function().length(readMaterialList).compareTo(0L) > 0)) {
            result.code = "1"; 
            result.msg = "已创建任务材料"; 

        } else {
            materialList = Buildins.function().listTransform(generateCateAndContentBkCustomizeServiceMapper.getAnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE(), (item) -> item.soundMaterialConfig); 
            for (Long index = 0L; index < materialList.size(); index++) {
                LambdaParamWrapper<SoundMaterialConfigEntity> item = new LambdaParamWrapper<>(materialList.get(index.intValue()));
                po = Buildins.function().newWithInitiation(new ReadingMaterialCategoryEntity(), _bean1 -> {
    _bean1.cover2 = item.param.materialPic; 
    _bean1.createUserId = userid.param; 
    _bean1.materialName = item.param.materialName; 
    _bean1.cover1 = _bean1.cover2; 
    _bean1.cover3 = _bean1.cover2; 
    _bean1.category = MaterTypeEnum.FIELD_8; 
    _bean1.materialConfigId = item.param.id; 
} ); 
                res = readingMaterialCategoryEntityService.create(po); 
                Buildins.function().add(list, Buildins.function().clone(res));
            } 

            contentList = generateCateAndContentBkCustomizeServiceMapper.getSql1(); 
            for (Long index = 0L; index < list.size(); index++) {
                LambdaParamWrapper<ReadingMaterialCategoryEntity> item = new LambdaParamWrapper<>(list.get(index.intValue()));
                start = (index * 50L); 
                end = (start + 50L); 
                if ((end.compareTo(Buildins.function().length(contentList)) > 0)) {
                    end = Buildins.function().length(contentList); 
                } else {
                } 

                splitList = Buildins.function().listSlice(contentList, start, end); 
                for (Long index1 = 0L; index1 < splitList.size(); index1++) {
                    LambdaParamWrapper<AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F> item1 = new LambdaParamWrapper<>(splitList.get(index1.intValue()));
                    detail = Buildins.function().newWithInitiation(new MaterialDetailEntity(), _bean1 -> {
    _bean1.category_id = item.param.id; 
    _bean1.content = item1.param.content; 
    _bean1.pinyin = item1.param.pinyin; 
} ); 
                    Buildins.function().add(insertDetailList, Buildins.function().clone(detail));
                } 

            } 

            if ((Buildins.function().length(insertDetailList).compareTo(0L) > 0)) {
                materialDetailEntityService.batchCreate(insertDetailList);
            } else {
            } 

            result.code = "0"; 
            result.msg = "成功"; 

        } 

        return result;
    } 

}
