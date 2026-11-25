package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class chi {
    public static final bhi Companion = new bhi();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final ihi e;

    public /* synthetic */ chi(int i, String str, String str2, String str3, String str4, ihi ihiVar) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, ahi.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = ihiVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof chi)) {
            return false;
        }
        chi chiVar = (chi) obj;
        return Intrinsics.f(this.a, chiVar.a) && Intrinsics.f(this.b, chiVar.b) && Intrinsics.f(this.c, chiVar.c) && Intrinsics.f(this.d, chiVar.d) && Intrinsics.f(this.e, chiVar.e);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        ihi ihiVar = this.e;
        return iHashCode + (ihiVar != null ? ihiVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ListHighlightApiModel(type=", this.a, ", title=", this.b, ", subtitle=");
        rr4.B(sbW, this.c, ", href=", this.d, ", metadata=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
