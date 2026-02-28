package com.defaulttenant.soundbridges.dataservice;

import com.defaulttenant.soundbridges.context.event.file.data.IDataAwareChangeService;
import com.defaulttenant.soundbridges.task.permission.model.DeployLogicAuthMetaData;
import com.defaulttenant.soundbridges.util.FileDataUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.WatchEvent;
import java.util.List;
import java.util.Map;

@Service
public class IamLogicAuthMetaDataService extends IDataAwareChangeService<Map<String, List<List<DeployLogicAuthMetaData>>>> {

    private final Logger logger = LoggerFactory.getLogger(IamLogicAuthMetaDataService.class);

    @Override
    public Map<String, List<List<DeployLogicAuthMetaData>>> loadData(String fileName, WatchEvent.Kind<?> kind) {
        logger.info("start load iam config loadData, fileName:{}",fileName);
        Map<String, List<List<DeployLogicAuthMetaData>>> listMap = FileDataUtils.getLogicAuthMetaData();
        logger.info("load iam config data finished");
        return listMap;
    }

    @Override
    public Path watchPath() throws IOException {
        return FileDataUtils.buildWatcherPath("permission");
    }
}
