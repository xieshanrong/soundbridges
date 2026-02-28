package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.QuickCateContentEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2501131139DA0F79DE8470C5A4DB3D3B; 
import com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct.ApiReturnOfTextCheckStructure; 
import com.defaulttenant.soundbridges.repository.CreateQuickCateConNameCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.QuickCateContentEntityService; 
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
public class CreateQuickCateConNameCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CreateQuickCateConNameCustomizeServiceMapper createQuickCateConNameCustomizeServiceMapper;

    @Autowired
    private TextCheckCustomizeService textCheckCustomizeService;

    @Autowired
    private QuickCateContentEntityService quickCateContentEntityService;

    public Long createQuickCateConName(String content, Long cId) {
        LambdaParamWrapper<String> contentWrapper = new LambdaParamWrapper<>(content);
        LambdaParamWrapper<Long> cIdWrapper = new LambdaParamWrapper<>(cId);
        QuickCateContentEntity res = new QuickCateContentEntity();
        ApiReturnOfTextCheckStructure res1 = new ApiReturnOfTextCheckStructure();
        String userid = "";
        List<AnonymousStructure_2501131139DA0F79DE8470C5A4DB3D3B> cateIdList = new ArrayList<>();
        Long result = 0L;
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        cateIdList = createQuickCateConNameCustomizeServiceMapper.getAnonymousStructure_2501131139DA0F79DE8470C5A4DB3D3B(userid, cIdWrapper.param); 
        if ((Buildins.function().length(cateIdList).compareTo(0L) > 0)) {
            res1 = textCheckCustomizeService.textCheck(contentWrapper.param); 
            if ((Buildins.function().notEquals(res1.rspdata.conclusionType, 1L))) {
                if ((Buildins.function().equals(res1.rspdata.conclusionType, 4L))) {
                    result = 511L; 
                } else {
                    result = 411L; 
                } 

                return result;
            } else {
            } 

            if ((Buildins.function().length(createQuickCateConNameCustomizeServiceMapper.getAnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF(cIdWrapper.param)).compareTo(20L) >= 0)) {
                result = 0L; 
            } else {
                res = quickCateContentEntityService.create(Buildins.function().newWithInitiation(new QuickCateContentEntity(), _bean1 -> {
    _bean1.content = contentWrapper.param; 
    _bean1.cateId = cIdWrapper.param; 
} )); 
                result = 1L; 
            } 

        } else {
            result = 511L; 
        } 

        return result;
    } 

}
