package com.defaulttenant.soundbridges.context.event.file;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.*;
import java.util.Objects;

import static java.nio.file.StandardWatchEventKinds.*;

public class FileEventWatcher implements Runnable {
    private final Logger logger = LoggerFactory.getLogger(FileEventWatcher.class);

    private final Path fileToWatch;
    private WatchService watcher;
    private WatchEvent.Kind<?>[] events;

    public FileEventWatcher(Path dir) throws IOException {
        this.fileToWatch = dir;
    }

    public Path getFileToWatch() {
        return fileToWatch;
    }

    public void setEvents(WatchEvent.Kind<?>[] events) {
        this.events = events;
    }

    private void watch() {
        try {
            watcher = FileSystems.getDefault().newWatchService();
            // 注册感兴趣的事件类型：文件创建、修改和删除
            if (Objects.nonNull(events)) {
                this.fileToWatch.register(watcher, events);
            } else {
                // 默认监听文件创建、修改和删除
                this.fileToWatch.register(watcher, ENTRY_CREATE, ENTRY_MODIFY, ENTRY_DELETE);
            }
            logger.info("start listen：{}", this.fileToWatch);
            while (true) {
                WatchKey key;
                try {
                    key = watcher.take(); // 等待事件发生
                } catch (InterruptedException | ClosedWatchServiceException e) {
                    return;
                }
                for (WatchEvent<?> event : key.pollEvents()) {
                    @SuppressWarnings("unchecked")
                    WatchEvent<Path> ev = (WatchEvent<Path>) event;
                    Path filename = ev.context();
                    if (event.kind() == ENTRY_CREATE) {
                        logger.info("file created：{}", filename);
                    } else if (event.kind() == ENTRY_MODIFY) {
                        logger.info("file modify：{}", filename);
                    } else if (event.kind() == ENTRY_DELETE) {
                        logger.info("file deleted：{}", filename);
                    }
                    FileEventManager.dispatchFileEvent(this, new FileEvent(filename.toString(), event.kind()));
                }
                boolean valid = key.reset();
                if (!valid) {
                    break; // 如果目录不再可访问，退出循环
                }
            }
        } catch (IOException e) {
            logger.error("监听文件失败", e);
        }
    }

    public void onDestroy() throws IOException {
        if (Objects.nonNull(watcher)) {
            // 确保关闭watcher资源
            watcher.close();
        }
    }

    @Override
    public void run() {
        watch();
    }
}