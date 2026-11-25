package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class lln {
    public static final kln Companion = new kln();
    public final Long a;
    public final String b;
    public final Double c;
    public final Integer d;
    public final Double e;

    public /* synthetic */ lln(int i, Long l, String str, Double d, Integer num, Double d2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = d;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = d2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lln)) {
            return false;
        }
        lln llnVar = (lln) obj;
        return Intrinsics.f(this.a, llnVar.a) && Intrinsics.f(this.b, llnVar.b) && Intrinsics.f(this.c, llnVar.c) && Intrinsics.f(this.d, llnVar.d) && Intrinsics.f(this.e, llnVar.e);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.c;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Double d2 = this.e;
        return iHashCode4 + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("Trail(trailId=", this.a, ", name=", this.b, ", rating=");
        sbG.append(this.c);
        sbG.append(", difficulty=");
        sbG.append(this.d);
        sbG.append(", distance=");
        sbG.append(this.e);
        sbG.append(")");
        return sbG.toString();
    }
}
