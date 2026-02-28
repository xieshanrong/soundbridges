package com.defaulttenant.soundbridges.dataservice;

import com.defaulttenant.soundbridges.config.Constants;
import com.defaulttenant.soundbridges.context.event.file.data.IDataAwareChangeService;
import com.defaulttenant.soundbridges.task.permission.model.DeployLogicAuthMetaData;
import com.defaulttenant.soundbridges.util.FileDataUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.core.type.TypeReference;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.WatchEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

@Service
public class IamAuthFilterDataService extends IDataAwareChangeService<List<Pattern>> {
    private final Logger logger = LoggerFactory.getLogger(IamAuthFilterDataService.class);

    @Override
    public List<Pattern> loadData(String fileName, WatchEvent.Kind<?> kind) {
        logger.info("start load iam config data, fileName:{}",fileName);
        Map<String, List<List<DeployLogicAuthMetaData>>> listMap = FileDataUtils.getLogicAuthMetaData();
        List<String> noAuthPaths = new ArrayList<>();
        for (String key : listMap.keySet()) {
            List<List<DeployLogicAuthMetaData>> deployLogicAuthMetaDataList = listMap.get(key);
            if (!CollectionUtils.isEmpty(deployLogicAuthMetaDataList) && CollectionUtils.isEmpty(deployLogicAuthMetaDataList.get(0))) {
                noAuthPaths.add(key);
            }
        }
        logger.info("load iam config data finished");
        return noAuthPaths2Pattern(noAuthPaths);
    }

    @Override
    public Path watchPath() throws IOException {
        return FileDataUtils.buildWatcherPath("permission");
    }

    private List<Pattern> noAuthPaths2Pattern(List<String> noAuthPaths) {
        List<Pattern> patterns = new ArrayList<>();
        for (String noAuthPathAndMethod : noAuthPaths) {
            // 处理以/id结尾的通用路径场景 /api/get/id:GET   -->  /api/get/[0-9a-zA-Z]+:GET
            if (noAuthPathAndMethod.contains(Constants.AUTH_FILTER_ID_SUFFIX)) {
                noAuthPathAndMethod = noAuthPathAndMethod.replace(Constants.AUTH_FILTER_ID_SUFFIX, "/[0-9a-zA-Z]+:");
            }
            Pattern pattern = Pattern.compile(noAuthPathAndMethod);
            patterns.add(pattern);
        }
        return patterns;
    }

}
