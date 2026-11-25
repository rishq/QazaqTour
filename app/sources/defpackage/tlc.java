package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tlc {
    private final String feedItem;
    private final int version;

    public tlc(String str, int i) {
        str.getClass();
        this.feedItem = str;
        this.version = i;
    }

    public static /* synthetic */ tlc copy$default(tlc tlcVar, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tlcVar.feedItem;
        }
        if ((i2 & 2) != 0) {
            i = tlcVar.version;
        }
        return tlcVar.copy(str, i);
    }

    public final String component1() {
        return this.feedItem;
    }

    public final int component2() {
        return this.version;
    }

    public final tlc copy(String str, int i) {
        str.getClass();
        return new tlc(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tlc)) {
            return false;
        }
        tlc tlcVar = (tlc) obj;
        return Intrinsics.f(this.feedItem, tlcVar.feedItem) && this.version == tlcVar.version;
    }

    public final String getFeedItem() {
        return this.feedItem;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Integer.hashCode(this.version) + (this.feedItem.hashCode() * 31);
    }

    public String toString() {
        return jwo.j(this.version, "FeedItemWithVersion(feedItem=", this.feedItem, ", version=", ")");
    }
}
