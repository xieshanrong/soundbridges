package com.defaulttenant.soundbridges.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.defaulttenant.soundbridges.task.permission.model.DeployPermissionPack;
import com.defaulttenant.soundbridges.task.permission.model.DeployLogicAuthMetaData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class FileDataUtils {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static final Logger log = LoggerFactory.getLogger(FileDataUtils.class);

    public static final boolean ENABLE_RESOURCE_HOT_RELOAD = true;

    public static final String RESOURCE_ROOT_PATH = "SYSTEM_RELOAD_RESOURCE_PATH";

    private static final boolean isFileTypeStartUp = new ClassPathResource("").isFile();

    public static <T> T readFileToCollect(String filePath, TypeReference<T> typeReference) {
        if (filePath == null) {
            log.error("filePath 为空");
            return null;
        }
        try (InputStream inputStream = getInputStream(filePath)) {
            if (inputStream == null) {
                log.warn("read file inputStream is null:{}", filePath);
                return null;
            }
            return objectMapper.readValue(inputStream, typeReference);
        } catch (Exception e) {
            log.error("readFileToCollect {} 读取失败", filePath, e);
            return null;
        }
    }

    private static InputStream getInputStream(String filePath) throws IOException {
        InputStream inputStream;
        if (ENABLE_RESOURCE_HOT_RELOAD) {
            String systemReloadResourcePath = getHotReloadResourcePath();
            // 没有设置监听目录，从classPath读取
            if (systemReloadResourcePath == null) {
                return fromClassPath(filePath);
            }
            log.info("readingFileToCollect filePath {}, systemReloadResourcePath {}", filePath, systemReloadResourcePath);
            File file = new File(systemReloadResourcePath + File.separator + filePath);
            if (file.exists()) {
                inputStream = Files.newInputStream(file.toPath());
            } else {
                // 说明是全量编译第一次启动，读classPath
                log.info("read文件 {} 不存在, 读取classPath下文件", filePath);
                inputStream = fromClassPath(filePath);
            }
        } else {
            inputStream = fromClassPath(filePath);
        }
        return inputStream;
    }

    private static InputStream fromClassPath(String filePath) throws IOException {
        ClassPathResource classPathResource = new ClassPathResource(filePath);
        return classPathResource.getInputStream();
    }

    private static String getHotReloadResourcePath() throws IOException {
        String systemReloadResourcePath = System.getenv(RESOURCE_ROOT_PATH);
        // 说明设置了监听目录，以监听目录为准
        if (systemReloadResourcePath != null) {
            return systemReloadResourcePath;
        }
        // 兼容本地源码文件启动
        if (isFileTypeStartUp) {
            return new ClassPathResource("").getFile().getPath();
        }
        // jar包形式启动
        return null;
    }

    public static DeployPermissionPack buildPermissionPack() {
        return FileDataUtils.readFileToCollect("permission/allPermissionsMetadata.json", new TypeReference<DeployPermissionPack>() {
        });
    }

    public synchronized static Path buildWatcherPath(String pathName) {
        try {
            if (enableResourceHotReload()) {
                String systemReloadResourcePath = getHotReloadResourcePath();
                if (systemReloadResourcePath == null) {
                    return null;
                }
                String filePath = systemReloadResourcePath + File.separator + pathName;
                File file = new File(filePath);
                if (!file.exists()) {
                    // 如果文件夹不存在，需要创建，因为全量发布时，是没有此文件夹的
                    boolean mkWatchDir = file.mkdirs();
                    if (!mkWatchDir) {
                        log.error("创建目录失败:{}", file.getAbsolutePath());
                    }
                }
                return Paths.get(file.getPath());
            }
        } catch (Exception exception) {
            log.error("构造监听文件目录失败", exception);
        }
        return null;
    }

    public static Map<String, List<List<DeployLogicAuthMetaData>>> getLogicAuthMetaData() {
        Map<String, List<List<DeployLogicAuthMetaData>>> logicAuthMetaData = new HashMap<>();
        DeployPermissionPack deployPermissionPack = buildPermissionPack();
        if (deployPermissionPack == null) {
            return logicAuthMetaData;
        }
        Map<String, List<List<DeployLogicAuthMetaData>>> logicAuthMetaDataCollect = deployPermissionPack.getLogicAuthMetaDataCollect();
        if (logicAuthMetaDataCollect == null) {
            return logicAuthMetaData;
        }
        return logicAuthMetaDataCollect;
    }

    public static boolean enableResourceHotReload() {
        return ENABLE_RESOURCE_HOT_RELOAD;
    }
}
