package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import defpackage.h18;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class TileStoreImportProgress implements Serializable {
    private final long erroredResourceCount;
    private final long importedResourceCount;
    private final long importedResourceSize;
    private final long requiredResourceBytes;
    private final long requiredResourceCount;
    private final long skippedResourceCount;
    private final long startTime;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileStoreImportProgress(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.startTime = j;
        this.erroredResourceCount = j2;
        this.skippedResourceCount = j3;
        this.importedResourceCount = j4;
        this.importedResourceSize = j5;
        this.requiredResourceCount = j6;
        this.requiredResourceBytes = j7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TileStoreImportProgress tileStoreImportProgress = (TileStoreImportProgress) obj;
        return this.startTime == tileStoreImportProgress.startTime && this.erroredResourceCount == tileStoreImportProgress.erroredResourceCount && this.skippedResourceCount == tileStoreImportProgress.skippedResourceCount && this.importedResourceCount == tileStoreImportProgress.importedResourceCount && this.importedResourceSize == tileStoreImportProgress.importedResourceSize && this.requiredResourceCount == tileStoreImportProgress.requiredResourceCount && this.requiredResourceBytes == tileStoreImportProgress.requiredResourceBytes;
    }

    public long getErroredResourceCount() {
        return this.erroredResourceCount;
    }

    public long getImportedResourceCount() {
        return this.importedResourceCount;
    }

    public long getImportedResourceSize() {
        return this.importedResourceSize;
    }

    public native double getProgressRate();

    public long getRequiredResourceBytes() {
        return this.requiredResourceBytes;
    }

    public long getRequiredResourceCount() {
        return this.requiredResourceCount;
    }

    public long getSkippedResourceCount() {
        return this.skippedResourceCount;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.startTime), Long.valueOf(this.erroredResourceCount), Long.valueOf(this.skippedResourceCount), Long.valueOf(this.importedResourceCount), Long.valueOf(this.importedResourceSize), Long.valueOf(this.requiredResourceCount), Long.valueOf(this.requiredResourceBytes));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[startTime: ");
        h18.t(sb, ", erroredResourceCount: ", this.startTime);
        h18.t(sb, ", skippedResourceCount: ", this.erroredResourceCount);
        h18.t(sb, ", importedResourceCount: ", this.skippedResourceCount);
        h18.t(sb, ", importedResourceSize: ", this.importedResourceCount);
        h18.t(sb, ", requiredResourceCount: ", this.importedResourceSize);
        h18.t(sb, ", requiredResourceBytes: ", this.requiredResourceCount);
        sb.append(RecordUtils.fieldToString(Long.valueOf(this.requiredResourceBytes)));
        sb.append("]");
        return sb.toString();
    }
}
