package com.alltrails.model.rpc.response;

import defpackage.jg3;
import defpackage.rr4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/alltrails/model/rpc/response/PageInfo;", "", "itemCount", "", "hasNextPage", "", "nextCursor", "", "prevCursor", "<init>", "(IZLjava/lang/String;Ljava/lang/String;)V", "getItemCount", "()I", "getHasNextPage", "()Z", "getNextCursor", "()Ljava/lang/String;", "getPrevCursor", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class PageInfo {
    private final boolean hasNextPage;
    private final int itemCount;
    private final String nextCursor;
    private final String prevCursor;

    public PageInfo(int i, boolean z, String str, String str2) {
        this.itemCount = i;
        this.hasNextPage = z;
        this.nextCursor = str;
        this.prevCursor = str2;
    }

    public static /* synthetic */ PageInfo copy$default(PageInfo pageInfo, int i, boolean z, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = pageInfo.itemCount;
        }
        if ((i2 & 2) != 0) {
            z = pageInfo.hasNextPage;
        }
        if ((i2 & 4) != 0) {
            str = pageInfo.nextCursor;
        }
        if ((i2 & 8) != 0) {
            str2 = pageInfo.prevCursor;
        }
        return pageInfo.copy(i, z, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getItemCount() {
        return this.itemCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasNextPage() {
        return this.hasNextPage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNextCursor() {
        return this.nextCursor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrevCursor() {
        return this.prevCursor;
    }

    public final PageInfo copy(int itemCount, boolean hasNextPage, String nextCursor, String prevCursor) {
        return new PageInfo(itemCount, hasNextPage, nextCursor, prevCursor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageInfo)) {
            return false;
        }
        PageInfo pageInfo = (PageInfo) other;
        return this.itemCount == pageInfo.itemCount && this.hasNextPage == pageInfo.hasNextPage && Intrinsics.f(this.nextCursor, pageInfo.nextCursor) && Intrinsics.f(this.prevCursor, pageInfo.prevCursor);
    }

    public final boolean getHasNextPage() {
        return this.hasNextPage;
    }

    public final int getItemCount() {
        return this.itemCount;
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    public final String getPrevCursor() {
        return this.prevCursor;
    }

    public int hashCode() {
        int iB = jg3.b(Integer.hashCode(this.itemCount) * 31, 31, this.hasNextPage);
        String str = this.nextCursor;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.prevCursor;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        int i = this.itemCount;
        boolean z = this.hasNextPage;
        String str = this.nextCursor;
        String str2 = this.prevCursor;
        StringBuilder sb = new StringBuilder("PageInfo(itemCount=");
        sb.append(i);
        sb.append(", hasNextPage=");
        sb.append(z);
        sb.append(", nextCursor=");
        return rr4.r(sb, str, ", prevCursor=", str2, ")");
    }
}
