package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F; 
import com.defaulttenant.soundbridges.repository.NewGenerateCateAndContentCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.MaterialDetailEntityService; 
import com.defaulttenant.soundbridges.service.entities.ReadingMaterialCategoryEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class NewGenerateCateAndContentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private NewGenerateCateAndContentCustomizeServiceMapper newGenerateCateAndContentCustomizeServiceMapper;

    @Autowired
    private PersonalMaterialsCustomizeService personalMaterialsCustomizeService;

    @Autowired
    private ReadingMaterialCategoryEntityService readingMaterialCategoryEntityService;

    @Autowired
    private MaterialDetailEntityService materialDetailEntityService;

    public StandardReturnStructure newGenerateCateAndContent() {
        List<SoundMaterialConfigEntity> materialList = new ArrayList<>();
        ReadingMaterialCategoryEntity po = new ReadingMaterialCategoryEntity();
        LambdaParamWrapper<ReadingMaterialCategoryEntity> res = new LambdaParamWrapper<>(new ReadingMaterialCategoryEntity());
        List<ReadingMaterialCategoryEntity> list = new ArrayList<>();
        List<MaterialDetailEntity> insertDetailList = new ArrayList<>();
        LambdaParamWrapper<String> userid = new LambdaParamWrapper<>("");
        List<ReadingMaterialCategoryEntity> readMaterialList = new ArrayList<>();
        List<AnonymousStructure_9A05E482DA3CFE6168EAD90FB9514E0F> newContentList = new ArrayList<>();
        Map<String, List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684>> latestMaterialList = new HashMap<>();
        List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684> listMaterial = new ArrayList<>();
        String idStr = "";
        List<MaterialDetailEntity> resList = new ArrayList<>();
        Long activityId = 0L;
        StandardReturnStructure result = new StandardReturnStructure();
        userid.param = GlobalContext.getSessionVariable().currentUser.userId; 
        activityId = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("followActivityId"), Long.class); 
        readMaterialList = Buildins.function().listTransform(newGenerateCateAndContentCustomizeServiceMapper.getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(userid.param), (item) -> item.readingMaterialCategory); 
        if ((Buildins.function().length(readMaterialList).compareTo(0L) > 0)) {
            result.code = "1"; 
            result.msg = "已创建任务材料"; 

        } else {
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("生成个人材料，用户为：")).append(Buildins.function().toString(userid.param)).toString()));
            materialList = Buildins.function().listTransform(newGenerateCateAndContentCustomizeServiceMapper.getAnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE(activityId), (item) -> item.soundMaterialConfig); 
            latestMaterialList = personalMaterialsCustomizeService.personalMaterials(); 
            for (Long index = 0L; index < materialList.size(); index++) {
                LambdaParamWrapper<SoundMaterialConfigEntity> item = new LambdaParamWrapper<>(materialList.get(index.intValue()));
                Buildins.function().clear(res.param, "deep");
                Buildins.function().clear(listMaterial, "deep");
                po = Buildins.function().newWithInitiation(new ReadingMaterialCategoryEntity(), _bean1 -> {
    _bean1.cover2 = item.param.materialPic; 
    _bean1.createUserId = userid.param; 
    _bean1.materialName = item.param.materialName; 
    _bean1.cover1 = _bean1.cover2; 
    _bean1.cover3 = _bean1.cover2; 
    _bean1.category = MaterTypeEnum.FIELD_8; 
    _bean1.materialConfigId = item.param.id; 
} ); 
                res.param = readingMaterialCategoryEntityService.create(po); 
                idStr = Buildins.function().convert(item.param.id, String.class); 
{
                    String _it0 = idStr;
                    if (Buildins.function().equals(_it0, "3277388239443968")) {
                        LCAP_LOGGER.info(Buildins.function().toString("第一本材料"));
                        List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684> currentLcpEachName_2 = Buildins.function().mapGet(latestMaterialList, "materialOne");
                        for (Long index1 = 0L; index1 < currentLcpEachName_2.size(); index1++) {
                            LambdaParamWrapper<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684> item1 = new LambdaParamWrapper<>(currentLcpEachName_2.get(index1.intValue()));
                            Buildins.function().add(resList, Buildins.function().clone(Buildins.function().newWithInitiation(new MaterialDetailEntity(), _bean1 -> {
    _bean1.content = item1.param.content; 
    _bean1.pinyin = item1.param.pinyin; 
    _bean1.category_id = res.param.id; 
} )));
                        } 

                    } else if (Buildins.function().equals(_it0, "3277388584187904")) {
                        LCAP_LOGGER.info(Buildins.function().toString("第二本材料"));
                        List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684> currentLcpEachName_3 = Buildins.function().mapGet(latestMaterialList, "materialTwo");
                        for (Long index1 = 0L; index1 < currentLcpEachName_3.size(); index1++) {
                            LambdaParamWrapper<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684> item1 = new LambdaParamWrapper<>(currentLcpEachName_3.get(index1.intValue()));
                            Buildins.function().add(resList, Buildins.function().clone(Buildins.function().newWithInitiation(new MaterialDetailEntity(), _bean1 -> {
    _bean1.content = item1.param.content; 
    _bean1.pinyin = item1.param.pinyin; 
    _bean1.category_id = res.param.id; 
} )));
                        } 

                    } else if (Buildins.function().equals(_it0, "3277388826089472")) {
                        LCAP_LOGGER.info(Buildins.function().toString("第三本材料"));
                        List<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684> currentLcpEachName_4 = Buildins.function().mapGet(latestMaterialList, "materialThree");
                        for (Long index1 = 0L; index1 < currentLcpEachName_4.size(); index1++) {
                            LambdaParamWrapper<AnonymousStructure_4F0729532AD226C4AC7FF39BB8D40684> item1 = new LambdaParamWrapper<>(currentLcpEachName_4.get(index1.intValue()));
                            Buildins.function().add(resList, Buildins.function().clone(Buildins.function().newWithInitiation(new MaterialDetailEntity(), _bean1 -> {
    _bean1.content = item1.param.content; 
    _bean1.pinyin = item1.param.pinyin; 
    _bean1.category_id = res.param.id; 
} )));
                        } 

                    } else {
                    } 

                } 
            } 

            if ((Buildins.function().length(resList).compareTo(0L) > 0)) {
                materialDetailEntityService.batchCreate(resList);
            } else {
            } 

            result.code = "0"; 
            result.msg = "成功"; 

        } 

        return result;
    } 

}
