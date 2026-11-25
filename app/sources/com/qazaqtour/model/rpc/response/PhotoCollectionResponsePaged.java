package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.Meta;
import defpackage.pd00;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J:\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0010¨\u0006#"}, d2 = {"Lcom/qazaqtour/model/rpc/response/PhotoCollectionResponsePaged;", "", "", "Lpd00;", "photos", "Lcom/qazaqtour/model/rpc/Meta;", "meta", "Lcom/qazaqtour/model/rpc/response/PageInfo;", "pageInfo", "<init>", "(Ljava/util/List;Lcom/qazaqtour/model/rpc/Meta;Lcom/qazaqtour/model/rpc/response/PageInfo;)V", "component1", "()Ljava/util/List;", "component2", "()Lcom/qazaqtour/model/rpc/Meta;", "component3", "()Lcom/qazaqtour/model/rpc/response/PageInfo;", "copy", "(Ljava/util/List;Lcom/qazaqtour/model/rpc/Meta;Lcom/qazaqtour/model/rpc/response/PageInfo;)Lcom/qazaqtour/model/rpc/response/PhotoCollectionResponsePaged;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getPhotos", "Lcom/qazaqtour/model/rpc/Meta;", "getMeta", "Lcom/qazaqtour/model/rpc/response/PageInfo;", "getPageInfo", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class PhotoCollectionResponsePaged {
    private final Meta meta;
    private final PageInfo pageInfo;
    private final List<pd00> photos;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoCollectionResponsePaged(List<? extends pd00> list, Meta meta, PageInfo pageInfo) {
        list.getClass();
        this.photos = list;
        this.meta = meta;
        this.pageInfo = pageInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoCollectionResponsePaged copy$default(PhotoCollectionResponsePaged photoCollectionResponsePaged, List list, Meta meta, PageInfo pageInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            list = photoCollectionResponsePaged.photos;
        }
        if ((i & 2) != 0) {
            meta = photoCollectionResponsePaged.meta;
        }
        if ((i & 4) != 0) {
            pageInfo = photoCollectionResponsePaged.pageInfo;
        }
        return photoCollectionResponsePaged.copy(list, meta, pageInfo);
    }

    public final List<pd00> component1() {
        return this.photos;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Meta getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PageInfo getPageInfo() {
        return this.pageInfo;
    }

    public final PhotoCollectionResponsePaged copy(List<? extends pd00> photos, Meta meta, PageInfo pageInfo) {
        photos.getClass();
        return new PhotoCollectionResponsePaged(photos, meta, pageInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoCollectionResponsePaged)) {
            return false;
        }
        PhotoCollectionResponsePaged photoCollectionResponsePaged = (PhotoCollectionResponsePaged) other;
        return Intrinsics.f(this.photos, photoCollectionResponsePaged.photos) && Intrinsics.f(this.meta, photoCollectionResponsePaged.meta) && Intrinsics.f(this.pageInfo, photoCollectionResponsePaged.pageInfo);
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final PageInfo getPageInfo() {
        return this.pageInfo;
    }

    public final List<pd00> getPhotos() {
        return this.photos;
    }

    public int hashCode() {
        int iHashCode = this.photos.hashCode() * 31;
        Meta meta = this.meta;
        int iHashCode2 = (iHashCode + (meta == null ? 0 : meta.hashCode())) * 31;
        PageInfo pageInfo = this.pageInfo;
        return iHashCode2 + (pageInfo != null ? pageInfo.hashCode() : 0);
    }

    public String toString() {
        return "PhotoCollectionResponsePaged(photos=" + this.photos + ", meta=" + this.meta + ", pageInfo=" + this.pageInfo + ")";
    }
}
