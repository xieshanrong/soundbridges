package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.QuestionResultStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6583170340A046BBFD1A6CB324D847F6; 
import com.defaulttenant.soundbridges.repository.GetQuestionTypeEnumCustomizeServiceMapper; 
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
public class GetQuestionTypeEnumCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetQuestionTypeEnumCustomizeServiceMapper getQuestionTypeEnumCustomizeServiceMapper;

    public Map<String, QuestionResultStructure> getQuestionTypeEnum() {
        List<AnonymousStructure_6583170340A046BBFD1A6CB324D847F6> resultList = new ArrayList<>();
        List<AnonymousStructure_6583170340A046BBFD1A6CB324D847F6> iconList = new ArrayList<>();
        List<AnonymousStructure_6583170340A046BBFD1A6CB324D847F6> activateIconList = new ArrayList<>();
        Map<String, QuestionResultStructure> mapQuestionResult = new HashMap<>();
        QuestionResultStructure QuestionResult = new QuestionResultStructure();
        Map<String, QuestionResultStructure> mapList = new HashMap<>();
        Map<String, QuestionResultStructure> result = new HashMap<>();
        resultList = getQuestionTypeEnumCustomizeServiceMapper.getAnonymousStructure_6583170340A046BBFD1A6CB324D847F6(); 
        iconList = getQuestionTypeEnumCustomizeServiceMapper.getAnonymousStructure_6583170340A046BBFD1A6CB324D847F61(); 
        activateIconList = getQuestionTypeEnumCustomizeServiceMapper.getAnonymousStructure_6583170340A046BBFD1A6CB324D847F62(); 
        if (((Buildins.function().length(resultList).compareTo(0L) > 0) && ((Buildins.function().length(iconList).compareTo(0L) > 0) && (Buildins.function().length(activateIconList).compareTo(0L) > 0)))) {
            for (Long index = 0L; index < resultList.size(); index++) {
                AnonymousStructure_6583170340A046BBFD1A6CB324D847F6 item = resultList.get(index.intValue());
                Buildins.function().clear(QuestionResult, "deep");
                QuestionResult.desc = item.sysDictItem.dict_value; 
                for (Long index1 = 0L; index1 < iconList.size(); index1++) {
                    AnonymousStructure_6583170340A046BBFD1A6CB324D847F6 item1 = iconList.get(index1.intValue());
                    if ((Buildins.function().equals(item.sysDictItem.dict_code, item1.sysDictItem.dict_code))) {
                        QuestionResult.icon = item1.sysDictItem.dict_value; 
                    } else {
                    } 

                } 

                for (Long index1 = 0L; index1 < activateIconList.size(); index1++) {
                    AnonymousStructure_6583170340A046BBFD1A6CB324D847F6 item1 = activateIconList.get(index1.intValue());
                    if ((Buildins.function().equals(item.sysDictItem.dict_code, item1.sysDictItem.dict_code))) {
                        QuestionResult.activateIcon = item1.sysDictItem.dict_value; 
                    } else {
                    } 

                } 

                Buildins.function().mapPut(mapList, item.sysDictItem.dict_code, Buildins.function().clone(QuestionResult));
            } 

            result = mapList; 
        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getQuestionTypeEnum回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
