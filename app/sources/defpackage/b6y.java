package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class b6y implements rxo {
    public static final a6y Companion = new a6y();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final x8v e;

    public /* synthetic */ b6y(int i, String str, String str2, String str3, String str4, x8v x8vVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = x8vVar;
        }
    }

    @Override // defpackage.rxo
    public final String a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b6y)) {
            return false;
        }
        b6y b6yVar = (b6y) obj;
        return Intrinsics.f(this.a, b6yVar.a) && Intrinsics.f(this.b, b6yVar.b) && Intrinsics.f(this.c, b6yVar.c) && Intrinsics.f(this.d, b6yVar.d) && Intrinsics.f(this.e, b6yVar.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        x8v x8vVar = this.e;
        return iHashCode4 + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("TableRowSectionDto(icon=", this.a, ", title=", this.b, ", subtitle=");
        rr4.B(sbW, this.c, ", sectionId=", this.d, ", eventProperties=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
