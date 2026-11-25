package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class yw20 {
    public static final xw20 Companion = new xw20();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public /* synthetic */ yw20(int i, String str, String str2, String str3, String str4, String str5) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, ww20.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yw20)) {
            return false;
        }
        yw20 yw20Var = (yw20) obj;
        return Intrinsics.f(this.a, yw20Var.a) && Intrinsics.f(this.b, yw20Var.b) && Intrinsics.f(this.c, yw20Var.c) && Intrinsics.f(this.d, yw20Var.d) && Intrinsics.f(this.e, yw20Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("WearSchemaSimpleTrail(trailCanonicalId=", this.a, ", title=", this.b, ", distance=");
        rr4.B(sbW, this.c, ", elevationGain=", this.d, ", profilePhotoUrl=");
        return u.p(sbW, this.e, ")");
    }

    public yw20(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }
}
