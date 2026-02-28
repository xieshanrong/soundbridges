package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_76F5ECC44523831A3D59B902B712312B; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_CA5EE3FF4E762A38261B57CDA3378E8B; 
import com.defaulttenant.soundbridges.repository.GetFileUrlByUserIdCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.FileUploadRecordEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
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
public class GetFileUrlByUserIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetFileUrlByUserIdCustomizeServiceMapper getFileUrlByUserIdCustomizeServiceMapper;

    @Autowired
    private FileUploadRecordEntityService fileUploadRecordEntityService;

    @Autowired
    private LatestFileBatchDownloadUrlCustomizeService latestFileBatchDownloadUrlCustomizeService;

    public String getFileUrlByUserId(String token) {
        String userId = "";
        List<AnonymousStructure_CA5EE3FF4E762A38261B57CDA3378E8B> resultList = new ArrayList<>();
        List<String> idListStr = new ArrayList<>();
        String MaterialRecordFrequercyList = "";
        String materialId = "";
        Boolean isRead = true;
        List<Long> idListInt = new ArrayList<>();
        List<AnonymousStructure_76F5ECC44523831A3D59B902B712312B> maxDataList = new ArrayList<>();
        AnonymousStructure_76F5ECC44523831A3D59B902B712312B maxData = new AnonymousStructure_76F5ECC44523831A3D59B902B712312B();
        LambdaParamWrapper<FileUploadRecordEntity> fupData = new LambdaParamWrapper<>(new FileUploadRecordEntity());
        String mateList = "";
        Long taskSecondId = 0L;
        List<SoundUserSubtaskEntity> soundUserSubtaskList = new ArrayList<>();
        String soundUserSubtask = "";
        Long materialDetailId = 0L;
        String fileUrl = "";
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        taskSecondId = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("taskSecondId"), Long.class); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getFileUrlByUserId入参userId：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",token：")).append(Buildins.function().toString(token)).append(Buildins.function().toString(",taskSecondId:")).append(Buildins.function().toString(taskSecondId)).toString()));
        soundUserSubtaskList = Buildins.function().listTransform(getFileUrlByUserIdCustomizeServiceMapper.getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(taskSecondId, userId), (item) -> item.soundUserSubtask); 
        if ((Buildins.function().length(soundUserSubtaskList).compareTo(0L) > 0)) {
            materialDetailId = Buildins.function().convert(Buildins.function().listHead(soundUserSubtaskList).materialId, Long.class); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("materialDetailId是什么：")).append(Buildins.function().toString(materialDetailId)).toString()));
            resultList = getFileUrlByUserIdCustomizeServiceMapper.getSql1(materialDetailId, userId); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("resultList是什么：")).append(Buildins.function().toString(resultList)).toString()));
            if ((Buildins.function().length(resultList).compareTo(0L) > 0)) {
                Buildins.function().clear(idListInt, "deep");
                idListStr = Buildins.function().split(Buildins.function().listHead(resultList).materialDetailIds, ",", true); 
                for (Long index1 = 0L; index1 < idListStr.size(); index1++) {
                    String item1 = idListStr.get(index1.intValue());
                    Buildins.function().add(idListInt, Buildins.function().fromString(item1, Long.class));
                } 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("idListInt是什么：")).append(Buildins.function().toString(idListInt)).toString()));
                maxDataList = getFileUrlByUserIdCustomizeServiceMapper.getSql2(idListInt, userId); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("maxData是什么：")).append(Buildins.function().toString(maxDataList)).toString()));
                if ((Buildins.function().length(maxDataList).compareTo(0L) > 0)) {
                    maxData = Buildins.function().listHead(maxDataList); 
                    fupData.param = fileUploadRecordEntityService.get(maxData.file_id); 
                    latestFileBatchDownloadUrlCustomizeService.latestFileBatchDownloadUrl(Buildins.function().newWithInitiation(new ArrayList<FileUploadRecordEntity>(), _list1 -> {
    _list1.add(fupData.param);
} ), token, userId);
                    fileUrl = fileUploadRecordEntityService.get(maxData.file_id).fileUrl; 
                } else {
                } 

            } else {
            } 

        } else {
        } 

        return fileUrl;
    } 

}
