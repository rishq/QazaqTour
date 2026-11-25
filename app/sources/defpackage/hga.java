package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class hga {
    public static final gga Companion = new gga();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public /* synthetic */ hga(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (59 != (i & 59)) {
            waj.j0(i, 59, fga.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        this.d = str4;
        this.e = str5;
        this.f = str6;
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str7;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hga)) {
            return false;
        }
        hga hgaVar = (hga) obj;
        return Intrinsics.f(this.a, hgaVar.a) && Intrinsics.f(this.b, hgaVar.b) && Intrinsics.f(this.c, hgaVar.c) && Intrinsics.f(this.d, hgaVar.d) && Intrinsics.f(this.e, hgaVar.e) && Intrinsics.f(this.f, hgaVar.f) && Intrinsics.f(this.g, hgaVar.g);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iA2 = fbu.a(fbu.a(fbu.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f);
        String str2 = this.g;
        return iA2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("NavigatorModal(modalType=", this.a, ", assetName=", this.b, ", title=");
        rr4.B(sbW, this.c, ", description=", this.d, ", buttonText=");
        rr4.B(sbW, this.e, ", dismissButtonText=", this.f, ", modalSubType=");
        return u.p(sbW, this.g, ")");
    }
}
