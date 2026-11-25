package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w1v {
    public final int a;
    public final dpb b;
    public final Long c;
    public final veb d;

    public w1v(int i, dpb dpbVar, Long l, veb vebVar) {
        this.a = i;
        this.b = dpbVar;
        this.c = l;
        this.d = vebVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1v)) {
            return false;
        }
        w1v w1vVar = (w1v) obj;
        return this.a == w1vVar.a && this.b == w1vVar.b && Intrinsics.f(this.c, w1vVar.c) && Intrinsics.f(this.d, w1vVar.d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        dpb dpbVar = this.b;
        int iHashCode2 = (iHashCode + (dpbVar == null ? 0 : dpbVar.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        veb vebVar = this.d;
        return iHashCode3 + (vebVar != null ? vebVar.hashCode() : 0);
    }

    public final String toString() {
        return "SearchItemInfo(searchResultPosition=" + this.a + ", itemType=" + this.b + ", trailRemoteId=" + this.c + ", poiLocation=" + this.d + ")";
    }

    public /* synthetic */ w1v(int i, dpb dpbVar, int i2) {
        this(i, (i2 & 2) != 0 ? null : dpbVar, null, null);
    }
}
