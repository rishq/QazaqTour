package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import defpackage.sh5;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class DownloadOptions implements Serializable {
    private final String localPath;
    private final int memoryThreshold;
    private HttpRequest request;
    private boolean resume;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public DownloadOptions(HttpRequest httpRequest, String str) {
        this.request = httpRequest;
        this.localPath = str;
        this.resume = false;
        this.memoryThreshold = 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DownloadOptions downloadOptions = (DownloadOptions) obj;
        return Objects.equals(this.request, downloadOptions.request) && Objects.equals(this.localPath, downloadOptions.localPath) && this.resume == downloadOptions.resume && this.memoryThreshold == downloadOptions.memoryThreshold;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public int getMemoryThreshold() {
        return this.memoryThreshold;
    }

    public HttpRequest getRequest() {
        return this.request;
    }

    public boolean getResume() {
        return this.resume;
    }

    public int hashCode() {
        return Objects.hash(this.request, this.localPath, Boolean.valueOf(this.resume), Integer.valueOf(this.memoryThreshold));
    }

    public void setRequest(HttpRequest httpRequest) {
        this.request = httpRequest;
    }

    public void setResume(boolean z) {
        this.resume = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[request: ");
        sb.append(RecordUtils.fieldToString(this.request));
        sb.append(", localPath: ");
        sh5.y(sb, this.localPath, ", resume: ");
        sb.append(RecordUtils.fieldToString(Boolean.valueOf(this.resume)));
        sb.append(", memoryThreshold: ");
        sb.append(RecordUtils.fieldToString(Integer.valueOf(this.memoryThreshold)));
        sb.append("]");
        return sb.toString();
    }

    public DownloadOptions(HttpRequest httpRequest, String str, boolean z, int i) {
        this.request = httpRequest;
        this.localPath = str;
        this.resume = z;
        this.memoryThreshold = i;
    }
}
