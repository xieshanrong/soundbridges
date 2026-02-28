package com.defaulttenant.soundbridges.context.event.file;

import com.defaulttenant.soundbridges.context.event.LCAPEvent;

import java.nio.file.WatchEvent;

/**
 * 文件事件
 */
public class FileEvent extends LCAPEvent {
    private String fileName;
    private WatchEvent.Kind<?> kind;

    public FileEvent(String fileName, WatchEvent.Kind<?> kind) {
        this.fileName = fileName;
        this.kind = kind;
    }

    public String getFileName() {
        return fileName;
    }

    public WatchEvent.Kind<?> getKind() {
        return kind;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setKind(WatchEvent.Kind<?> kind) {
        this.kind = kind;
    }
}