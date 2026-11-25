package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vd4 implements wd4 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final td4 e;
    public final qrw f;
    public final wyw g;

    public vd4(long j, String str, String str2, String str3, qrw qrwVar, wyw wywVar) {
        d6e.y(str, str2, str3);
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = td4.a;
        this.f = qrwVar;
        this.g = wywVar;
    }

    @Override // defpackage.wd4
    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd4)) {
            return false;
        }
        vd4 vd4Var = (vd4) obj;
        return q30.a(this.a, vd4Var.a) && Intrinsics.f(this.b, vd4Var.b) && Intrinsics.f(this.c, vd4Var.c) && Intrinsics.f(this.d, vd4Var.d) && this.e.equals(vd4Var.e) && this.f.equals(vd4Var.f) && this.g.equals(vd4Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((((this.d.hashCode() + fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31) - 512594906) * 31)) * 31);
    }

    public final String toString() {
        String strB = q30.b(this.a);
        String strR = e250.R(this.d);
        StringBuilder sbW = rr4.w("NotJoined(id=", strB, ", title=", this.b, ", subTitle=");
        rr4.B(sbW, this.c, ", logoUrl=", strR, ", cta=");
        sbW.append(this.e);
        sbW.append(", socialProofViewState=");
        sbW.append(this.f);
        sbW.append(", sponsorViewState=");
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }
}
