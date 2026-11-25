package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import defpackage.h18;
import defpackage.sh5;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ResponseInfo implements Serializable {
    private final ResourceRequestError error;
    private final String etag;
    private final Date expires;
    private final Date modified;
    private final boolean mustRevalidate;
    private final boolean noContent;
    private final boolean notModified;
    private final long size;
    private final ResponseSourceType source;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ResponseInfo(boolean z, boolean z2, boolean z3, ResponseSourceType responseSourceType, long j, Date date, Date date2, String str, ResourceRequestError resourceRequestError) {
        this.noContent = z;
        this.notModified = z2;
        this.mustRevalidate = z3;
        this.source = responseSourceType;
        this.size = j;
        this.modified = date;
        this.expires = date2;
        this.etag = str;
        this.error = resourceRequestError;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ResponseInfo.class != obj.getClass()) {
            return false;
        }
        ResponseInfo responseInfo = (ResponseInfo) obj;
        return this.noContent == responseInfo.noContent && this.notModified == responseInfo.notModified && this.mustRevalidate == responseInfo.mustRevalidate && Objects.equals(this.source, responseInfo.source) && this.size == responseInfo.size && Objects.equals(this.modified, responseInfo.modified) && Objects.equals(this.expires, responseInfo.expires) && Objects.equals(this.etag, responseInfo.etag) && Objects.equals(this.error, responseInfo.error);
    }

    public ResourceRequestError getError() {
        return this.error;
    }

    public String getEtag() {
        return this.etag;
    }

    public Date getExpires() {
        return this.expires;
    }

    public Date getModified() {
        return this.modified;
    }

    public boolean getMustRevalidate() {
        return this.mustRevalidate;
    }

    public boolean getNoContent() {
        return this.noContent;
    }

    public boolean getNotModified() {
        return this.notModified;
    }

    public long getSize() {
        return this.size;
    }

    public ResponseSourceType getSource() {
        return this.source;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.noContent), Boolean.valueOf(this.notModified), Boolean.valueOf(this.mustRevalidate), this.source, Long.valueOf(this.size), this.modified, this.expires, this.etag, this.error);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[noContent: ");
        sb.append(RecordUtils.fieldToString(Boolean.valueOf(this.noContent)));
        sb.append(", notModified: ");
        sb.append(RecordUtils.fieldToString(Boolean.valueOf(this.notModified)));
        sb.append(", mustRevalidate: ");
        sb.append(RecordUtils.fieldToString(Boolean.valueOf(this.mustRevalidate)));
        sb.append(", source: ");
        sb.append(RecordUtils.fieldToString(this.source));
        sb.append(", size: ");
        h18.t(sb, ", modified: ", this.size);
        sb.append(RecordUtils.fieldToString(this.modified));
        sb.append(", expires: ");
        sb.append(RecordUtils.fieldToString(this.expires));
        sb.append(", etag: ");
        sh5.y(sb, this.etag, ", error: ");
        sb.append(RecordUtils.fieldToString(this.error));
        sb.append("]");
        return sb.toString();
    }
}
