package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ud4 implements wd4 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final float h;
    public final int i;
    public final qrw j;
    public final wyw k;

    public ud4(long j, String str, String str2, String str3, String str4, String str5, int i, float f, int i2, qrw qrwVar, wyw wywVar) {
        d6e.z(str, str2, str3, str5);
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = i;
        this.h = f;
        this.i = i2;
        this.j = qrwVar;
        this.k = wywVar;
    }

    @Override // defpackage.wd4
    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ud4) {
            ud4 ud4Var = (ud4) obj;
            if (q30.a(this.a, ud4Var.a) && Intrinsics.f(this.b, ud4Var.b) && Intrinsics.f(this.c, ud4Var.c) && Intrinsics.f(this.d, ud4Var.d) && Intrinsics.f(this.e, ud4Var.e) && Intrinsics.f(this.f, ud4Var.f) && this.g == ud4Var.g && Float.compare(this.h, ud4Var.h) == 0 && this.i == ud4Var.i && this.j.equals(ud4Var.j) && this.k.equals(ud4Var.k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        return this.k.hashCode() + ((this.j.hashCode() + d6e.a(this.i, h18.b(d6e.a(this.g, fbu.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.f), 31), this.h, 31), 31)) * 31);
    }

    public final String toString() {
        String strB = q30.b(this.a);
        String strR = e250.R(this.f);
        String strI = u.i("ProgressFraction(value=", this.h, ")");
        StringBuilder sbW = rr4.w("Joined(id=", strB, ", title=", this.b, ", subTitle=");
        rr4.B(sbW, this.c, ", label=", this.d, ", trailingLabel=");
        rr4.B(sbW, this.e, ", logoUrl=", strR, ", currentProgress=");
        jwo.n(this.g, ", progressFraction=", strI, ", targetProgress=", sbW);
        sbW.append(this.i);
        sbW.append(", socialProofViewState=");
        sbW.append(this.j);
        sbW.append(", sponsorViewState=");
        sbW.append(this.k);
        sbW.append(")");
        return sbW.toString();
    }
}
