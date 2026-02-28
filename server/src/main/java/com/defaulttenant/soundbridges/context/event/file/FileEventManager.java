package com.defaulttenant.soundbridges.context.event.file;

import com.defaulttenant.soundbridges.context.event.LCAPEventAsyncListener;
import com.defaulttenant.soundbridges.context.event.LCAPEventListener;
import com.defaulttenant.soundbridges.util.FileDataUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.util.CollectionUtils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 低代码文件事件管理器
 */
public class FileEventManager {
    private static final Logger logger = LoggerFactory.getLogger(FileEventManager.class);
    private static final ThreadFactory fileEventWatchThreadFactory = new FileWatcherThreadFactory("FileEvent_Watch_Thread");
    private static final Executor fileEventHandleTaskExecutor = new SimpleAsyncTaskExecutor("FileEvent_Handle_Thread");
    private static final Map<Path, FileEventWatcher> fileWatcherPathMap = new ConcurrentHashMap<>();
    private static final Map<LCAPEventListener<FileEvent>, FileEventWatcher> fileListenerListMap = new ConcurrentHashMap<>();

    /**
     * 注册文件监听器
     *
     * @param dir
     * @param listener
     * @throws IOException
     */
    public static synchronized void register(Path dir, LCAPEventListener<FileEvent> listener) throws IOException {
        if (!FileDataUtils.enableResourceHotReload()) {
            logger.info("当前环境未开启配置文件热加载");
            return;
        }
        if (dir == null) {
            logger.info("监听文件目录不能为空");
            return;
        }
        FileEventWatcher fileEventWatcher = fileWatcherPathMap.get(dir);
        if (Objects.isNull(fileEventWatcher)) {
            fileEventWatcher = new FileEventWatcher(dir);
            fileEventWatchThreadFactory.newThread(fileEventWatcher).start();
            fileWatcherPathMap.put(dir, fileEventWatcher);
        }
        fileListenerListMap.put(listener, fileEventWatcher);
    }

    public static List<LCAPEventListener<FileEvent>> findAllListenersByFileWatcher(FileEventWatcher fileEventWatcher) {
        List<LCAPEventListener<FileEvent>> fileEventListeners = new ArrayList<>();
        fileListenerListMap.keySet().forEach(listener -> {
            if (fileListenerListMap.get(listener) == fileEventWatcher) {
                fileEventListeners.add(listener);
            }
        });
        return fileEventListeners;
    }

    public static void dispatchFileEvent(FileEventWatcher fileEventWatcher, FileEvent fileEvent) {
        if (fileEventWatcher == null) {
            return;
        }
        // 找到所有监听器
        List<LCAPEventListener<FileEvent>> fileEventListeners = findAllListenersByFileWatcher(fileEventWatcher);
        if (CollectionUtils.isEmpty(fileEventListeners)) {
            return;
        }
        // 异步通知监听器
        fileEventListeners.forEach(listener -> {
            if (listener instanceof LCAPEventAsyncListener) {
                //文件事件，默认异步执行
                fileEventHandleTaskExecutor.execute(() -> {
                    try {
                        listener.handleEvent(fileEvent);
                    } catch (Exception e) {
                        logger.error("notify file watcher task error", e);
                    }
                });
            } else {
                try {
                    listener.handleEvent(fileEvent);
                } catch (Exception e) {
                    logger.error("notify file watcher task error", e);
                }
            }
        });
    }

    /**
     * 优雅停掉FileWatcher
     */
    public static synchronized void unregister(LCAPEventListener<FileEvent> listener) throws IOException {
        if (!FileDataUtils.enableResourceHotReload()) {
            return;
        }
        FileEventWatcher fileEventWatcher = fileListenerListMap.remove(listener);
        if (fileEventWatcher != null && findAllListenersByFileWatcher(fileEventWatcher).size() == 1) {
            fileEventWatcher.onDestroy();
            fileWatcherPathMap.remove(fileEventWatcher.getFileToWatch());
        }
    }


    public static class FileWatcherThreadFactory implements ThreadFactory {
        private final String namePrefix;
        private final AtomicInteger threadNumber = new AtomicInteger(1);

        public FileWatcherThreadFactory(String namePrefix) {
            this.namePrefix = namePrefix;
        }

        @Override
        public Thread newThread(@NotNull Runnable r) {
            Thread t = new Thread(r, namePrefix + threadNumber.getAndIncrement());
            if (t.isDaemon()) {
                t.setDaemon(false); // 确保线程不是守护线程
            }
            if (t.getPriority() != Thread.NORM_PRIORITY) {
                t.setPriority(Thread.NORM_PRIORITY); // 设置优先级为正常
            }
            return t;
        }
    }

    public static Executor getFileEventHandleTaskExecutor() {
        return fileEventHandleTaskExecutor;
    }

}