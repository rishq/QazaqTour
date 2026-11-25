package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class pqv {
    public static final oqv Companion = new oqv();
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final grv f;

    public /* synthetic */ pqv(int i, long j, String str, String str2, String str3, String str4, grv grvVar) {
        if (59 != (i & 59)) {
            waj.j0(i, 59, nqv.a.getDescriptor());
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
        this.e = str4;
        this.f = grvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pqv)) {
            return false;
        }
        pqv pqvVar = (pqv) obj;
        return this.a == pqvVar.a && Intrinsics.f(this.b, pqvVar.b) && Intrinsics.f(this.c, pqvVar.c) && Intrinsics.f(this.d, pqvVar.d) && Intrinsics.f(this.e, pqvVar.e) && Intrinsics.f(this.f, pqvVar.f);
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return this.f.hashCode() + fbu.a(fbu.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "SessionDataProperty(timestamp=", ", key=", this.b);
        rr4.B(sbS, ", value=", this.c, ", subsystem=", this.d);
        sbS.append(", category=");
        sbS.append(this.e);
        sbS.append(", sourceInfo=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }

    public pqv(long j, String str, String str2, String str3, String str4, grv grvVar) {
        d6e.y(str, str3, str4);
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = grvVar;
    }
}
