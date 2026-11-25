package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class qla {
    public static final pla Companion = new pla();
    public final String a;
    public final cka b;
    public final String c;
    public final cka d;
    public final String e;
    public final String f;
    public final String g;

    public /* synthetic */ qla(int i, String str, cka ckaVar, String str2, cka ckaVar2, String str3, String str4, String str5) {
        if (16 != (i & 16)) {
            waj.j0(i, 16, ola.a.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = ckaVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = ckaVar2;
        }
        this.e = str3;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qla)) {
            return false;
        }
        qla qlaVar = (qla) obj;
        return Intrinsics.f(this.a, qlaVar.a) && Intrinsics.f(this.b, qlaVar.b) && Intrinsics.f(this.c, qlaVar.c) && Intrinsics.f(this.d, qlaVar.d) && Intrinsics.f(this.e, qlaVar.e) && Intrinsics.f(this.f, qlaVar.f) && Intrinsics.f(this.g, qlaVar.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        cka ckaVar = this.b;
        int iHashCode2 = (iHashCode + (ckaVar == null ? 0 : ckaVar.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        cka ckaVar2 = this.d;
        int iA = fbu.a((iHashCode3 + (ckaVar2 == null ? 0 : ckaVar2.hashCode())) * 31, 31, this.e);
        String str3 = this.f;
        int iHashCode4 = (iA + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Theme(backgroundColor=");
        sb.append(this.a);
        sb.append(", backgroundImage=");
        sb.append(this.b);
        sb.append(", cardColor=");
        sb.append(this.c);
        sb.append(", cardImage=");
        sb.append(this.d);
        sb.append(", textColor=");
        rr4.B(sb, this.e, ", textColorSecondary=", this.f, ", accentColor=");
        return u.p(sb, this.g, ")");
    }
}
