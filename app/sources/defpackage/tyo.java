package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tyo {
    public final long a;
    public final mon b;
    public final pun c;
    public final String d;
    public final Long e;
    public final String f;

    public tyo(long j, mon monVar, pun punVar, String str, Long l, String str2) {
        this.a = j;
        this.b = monVar;
        this.c = punVar;
        this.d = str;
        this.e = l;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tyo)) {
            return false;
        }
        tyo tyoVar = (tyo) obj;
        return this.a == tyoVar.a && Intrinsics.f(this.b, tyoVar.b) && this.c == tyoVar.c && Intrinsics.f(this.d, tyoVar.d) && Intrinsics.f(this.e, tyoVar.e) && this.f.equals(tyoVar.f);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        mon monVar = this.b;
        int iHashCode2 = (iHashCode + (monVar == null ? 0 : Long.hashCode(monVar.a))) * 31;
        pun punVar = this.c;
        int iHashCode3 = (iHashCode2 + (punVar == null ? 0 : punVar.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.e;
        return this.f.hashCode() + ((iHashCode4 + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PagedObservation(localId=" + this.a + ", canonicalId=" + this.b + ", status=" + this.c + ", name=" + this.d + ", datetimeMillis=" + this.e + ", imageFilePath=" + this.f + ")";
    }
}
