package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E1EE631B2D386EAB7E9D8FBA02904D64; 
import com.defaulttenant.soundbridges.repository.FetchGeneralModelUrlCustomizeServiceMapper; 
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
public class FetchGeneralModelUrlCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private FetchGeneralModelUrlCustomizeServiceMapper fetchGeneralModelUrlCustomizeServiceMapper;

    @Autowired
    private LatestFileBatchDownloadUrlCustomizeService latestFileBatchDownloadUrlCustomizeService;

    public String fetchGeneralModelUrl() {
        List<FileUploadRecordEntity> list = new ArrayList<>();
        Map<String, List<FileUploadRecordEntity>> map = new HashMap<>();
        List<String> userList = new ArrayList<>();
        List<AnonymousStructure_E1EE631B2D386EAB7E9D8FBA02904D64> tokenList = new ArrayList<>();
        Map<String, List<AnonymousStructure_E1EE631B2D386EAB7E9D8FBA02904D64>> groupList = new HashMap<>();
        List<AnonymousStructure_E1EE631B2D386EAB7E9D8FBA02904D64> newTokenList = new ArrayList<>();
        AnonymousStructure_E1EE631B2D386EAB7E9D8FBA02904D64 tokenHead = new AnonymousStructure_E1EE631B2D386EAB7E9D8FBA02904D64();
        String result = "";
        list = Buildins.function().listTransform(fetchGeneralModelUrlCustomizeServiceMapper.getAnonymousStructure_7CC303023B16FC6482D95AF40ABD7523(), (item) -> item.fileUploadRecord); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            map = Buildins.function().listGroupBy(list, (item) -> item.userid); 
            userList = Buildins.function().mapKeys(map); 
            tokenList = Buildins.function().listTransform(fetchGeneralModelUrlCustomizeServiceMapper.getAnonymousStructure_E41468642A005CAE6ECCA0C7C7999C56(userList), (item) -> item.cloudDiskRecord); 
            groupList = Buildins.function().listGroupBy(tokenList, (item) -> item.userId); 
            for (Long index = 0L; index < userList.size(); index++) {
                String item = userList.get(index.intValue());
                newTokenList = Buildins.function().mapGet(groupList, item); 
                if ((Buildins.function().length(newTokenList).compareTo(0L) > 0)) {
                    tokenHead = Buildins.function().listHead(newTokenList); 
                    latestFileBatchDownloadUrlCustomizeService.latestFileBatchDownloadUrl(Buildins.function().mapGet(map, item), tokenHead.token, item);
                } else {
                } 

            } 

            result = "成功获取url"; 
        } else {
            result = "数据为空，请先拉去数据！"; 
        } 

        return result;
    } 

}
