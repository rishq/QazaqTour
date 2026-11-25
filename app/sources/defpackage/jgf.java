package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class jgf {
    public static final fgf Companion = new fgf();
    public static final xvh[] h = {null, null, null, null, null, null, myh.a(f2i.PUBLICATION, new a7f(12))};
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final double e;
    public final String f;
    public final List g;

    public /* synthetic */ jgf(int i, long j, String str, String str2, String str3, double d, String str4, List list) {
        if (27 != (i & 27)) {
            waj.j0(i, 27, egf.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        this.d = str3;
        this.e = d;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jgf)) {
            return false;
        }
        jgf jgfVar = (jgf) obj;
        return this.a == jgfVar.a && Intrinsics.f(this.b, jgfVar.b) && Intrinsics.f(this.c, jgfVar.c) && Intrinsics.f(this.d, jgfVar.d) && Double.compare(this.e, jgfVar.e) == 0 && Intrinsics.f(this.f, jgfVar.f) && Intrinsics.f(this.g, jgfVar.g);
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iA2 = jg3.a(this.e, fbu.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31);
        String str2 = this.f;
        int iHashCode = (iA2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.g;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "GuidesLocationParkApiModel(id=", ", name=", this.b);
        rr4.B(sbS, ", shortName=", this.c, ", stateName=", this.d);
        jg3.o(sbS, ", popularity=", this.e, ", areaType=");
        sbS.append(this.f);
        sbS.append(", guides=");
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }

    public jgf(long j, String str, String str2, String str3, double d, String str4, ArrayList arrayList) {
        str3.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = d;
        this.f = str4;
        this.g = arrayList;
    }
}
