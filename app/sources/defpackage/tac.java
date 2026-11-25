package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tac {
    public final String a;
    public final String b;
    public final long c;
    public final Long d;
    public final boolean e;

    public tac(String str, String str2, long j, Long l, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = l;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tac)) {
            return false;
        }
        tac tacVar = (tac) obj;
        return this.a.equals(tacVar.a) && this.b.equals(tacVar.b) && this.c == tacVar.c && Intrinsics.f(this.d, tacVar.d) && this.e == tacVar.e;
    }

    public final int hashCode() {
        int iB = u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Long l = this.d;
        return Boolean.hashCode(this.e) + ((iB + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("FallFoliageTier(layerId=", this.a, ", sourceLayer=", this.b, ", minZoom=");
        sbW.append(this.c);
        sbW.append(", maxZoom=");
        sbW.append(this.d);
        return coi.m(sbW, ", isOutline=", this.e, ")");
    }
}
