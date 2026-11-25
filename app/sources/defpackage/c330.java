package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class c330 {
    public static final b330 Companion = new b330();
    public static final xvh[] f = {null, null, null, myh.a(f2i.PUBLICATION, new wx10(21)), null};
    public final String a;
    public final String b;
    public final String c;
    public final w230 d;
    public final String e;

    public /* synthetic */ c330(int i, String str, String str2, String str3, w230 w230Var, String str4) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, a330.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = w230Var;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c330)) {
            return false;
        }
        c330 c330Var = (c330) obj;
        return Intrinsics.f(this.a, c330Var.a) && Intrinsics.f(this.b, c330Var.b) && Intrinsics.f(this.c, c330Var.c) && this.d == c330Var.d && Intrinsics.f(this.e, c330Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("SunAndMoon(sunrise=", this.a, ", sunset=", this.b, ", totalDaylightDescription=");
        sbW.append(this.c);
        sbW.append(", moonPhase=");
        sbW.append(this.d);
        sbW.append(", moonPhaseDescription=");
        return u.p(sbW, this.e, ")");
    }
}
