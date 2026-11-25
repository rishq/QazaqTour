package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import defpackage.h18;
import defpackage.sh5;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ResourceLoadResult implements Serializable {
    private final boolean belongsToGroup;
    private final String contentType;
    private final ResourceData data;
    private final String etag;
    private final Date expires;
    private final boolean immutable;
    private final boolean mustRevalidate;
    private final ResourceLoadStatus status;
    private final long totalBytes;
    private final long transferredBytes;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public ResourceLoadResult(ResourceData resourceData, ResourceLoadStatus resourceLoadStatus, boolean z, boolean z2, Date date, long j, long j2, String str, String str2, boolean z3) {
        this.data = resourceData;
        this.status = resourceLoadStatus;
        this.immutable = z;
        this.mustRevalidate = z2;
        this.expires = date;
        this.totalBytes = j;
        this.transferredBytes = j2;
        this.contentType = str;
        this.etag = str2;
        this.belongsToGroup = z3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResourceLoadResult resourceLoadResult = (ResourceLoadResult) obj;
        return Objects.equals(this.data, resourceLoadResult.data) && Objects.equals(this.status, resourceLoadResult.status) && this.immutable == resourceLoadResult.immutable && this.mustRevalidate == resourceLoadResult.mustRevalidate && Objects.equals(this.expires, resourceLoadResult.expires) && this.totalBytes == resourceLoadResult.totalBytes && this.transferredBytes == resourceLoadResult.transferredBytes && Objects.equals(this.contentType, resourceLoadResult.contentType) && Objects.equals(this.etag, resourceLoadResult.etag) && this.belongsToGroup == resourceLoadResult.belongsToGroup;
    }

    public boolean getBelongsToGroup() {
        return this.belongsToGroup;
    }

    public String getContentType() {
        return this.contentType;
    }

    public ResourceData getData() {
        return this.data;
    }

    public String getEtag() {
        return this.etag;
    }

    public Date getExpires() {
        return this.expires;
    }

    public boolean getImmutable() {
        return this.immutable;
    }

    public boolean getMustRevalidate() {
        return this.mustRevalidate;
    }

    public ResourceLoadStatus getStatus() {
        return this.status;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public long getTransferredBytes() {
        return this.transferredBytes;
    }

    public int hashCode() {
        return Objects.hash(this.data, this.status, Boolean.valueOf(this.immutable), Boolean.valueOf(this.mustRevalidate), this.expires, Long.valueOf(this.totalBytes), Long.valueOf(this.transferredBytes), this.contentType, this.etag, Boolean.valueOf(this.belongsToGroup));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[data: ");
        sb.append(RecordUtils.fieldToString(this.data));
        sb.append(", status: ");
        sb.append(RecordUtils.fieldToString(this.status));
        sb.append(", immutable: ");
        sb.append(RecordUtils.fieldToString(Boolean.valueOf(this.immutable)));
        sb.append(", mustRevalidate: ");
        sb.append(RecordUtils.fieldToString(Boolean.valueOf(this.mustRevalidate)));
        sb.append(", expires: ");
        sb.append(RecordUtils.fieldToString(this.expires));
        sb.append(", totalBytes: ");
        h18.t(sb, ", transferredBytes: ", this.totalBytes);
        h18.t(sb, ", contentType: ", this.transferredBytes);
        sh5.y(sb, this.contentType, ", etag: ");
        sh5.y(sb, this.etag, ", belongsToGroup: ");
        sb.append(RecordUtils.fieldToString(Boolean.valueOf(this.belongsToGroup)));
        sb.append("]");
        return sb.toString();
    }
}
