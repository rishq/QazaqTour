package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ogo {
    public static final ngo Companion = new ngo();
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ ogo(int i, String str, String str2, String str3, String str4) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, mgo.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ogo)) {
            return false;
        }
        ogo ogoVar = (ogo) obj;
        return Intrinsics.f(this.a, ogoVar.a) && Intrinsics.f(this.b, ogoVar.b) && Intrinsics.f(this.c, ogoVar.c) && Intrinsics.f(this.d, ogoVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return rr4.r(rr4.w("Param(name=", this.a, ", key=", this.b, ", icon="), this.c, ", value=", this.d, ")");
    }
}
